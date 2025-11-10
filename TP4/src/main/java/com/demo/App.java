package com.demo;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("booksPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Create Publisher
        Publisher publisher = new Publisher("Oussama Editions");

        // Create Categories
        Category cat1 = new Category("Science");
        Category cat2 = new Category("Technology");

        // Create Book
        Book book = new Book("AI & Sustainability", 120.0);
        book.setPublisher(publisher);
        book.setCategories(Arrays.asList(cat1, cat2));

        // Create Reviews
        Review r1 = new Review("Excellent resource!", 5);
        Review r2 = new Review("Well written.", 4);
        r1.setBook(book);
        r2.setBook(book);
        book.setReviews(Arrays.asList(r1, r2));

        // Persist
        em.persist(publisher);
        em.persist(book);

        em.getTransaction().commit();

        // --- Queries ---
        System.out.println("Books in 'Science' category:");
        em.createQuery("SELECT b FROM Book b JOIN b.categories c WHERE c.name = :name", Book.class)
                .setParameter("name", "Science")
                .getResultList()
                .forEach(b -> System.out.println(b.getTitle()));

   
        deleteBook(em, new Long(3));
        //updateBookPrice(em,new Long(2),150.0);

        em.close();
        emf.close();
    }

    private static void deleteBook(EntityManager em, Long bookId) {
        em.getTransaction().begin();
        Book book = em.find(Book.class, bookId);
        if (book != null) {
            em.remove(book);
            System.out.println("Book deleted: " + book.getTitle());
        } else {
            System.out.println("Book not found: " + bookId);
        }
        em.getTransaction().commit();
    }

    private static void updateBookPrice(EntityManager em, Long bookId, double newPrice) {
        em.getTransaction().begin();
        Book book = em.find(Book.class, bookId);
        if (book != null) {
            System.out.println("Updating price for book: " + book.getTitle());
            book.setPrice(newPrice);
        } else {
            System.out.println("Book not found: " + bookId);
        }
        em.getTransaction().commit();
    }
}
