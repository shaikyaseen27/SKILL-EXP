package com.inventory.demo;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import com.inventory.entity.Product;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {
            // Uncomment to load data once:
            // ProductDataLoader.loadSampleProducts(session);

            // Task 3a: Sort by price ascending
            sortProductsByPriceAscending(session);

            // Task 3b: Sort by price descending
            sortProductsByPriceDescending(session);

            // Task 4: Sort by quantity descending
            sortProductsByQuantityDescending(session);

            // Task 5a: First 3 products
            getFirstThreeProducts(session);

            // Task 5b: Next 3 products
            getNextThreeProducts(session);

            // Task 5c: Generic pagination
            getPaginatedProducts(session, 1, 3);
            getPaginatedProducts(session, 2, 3);

            // Task 6a: Count total
            countTotalProducts(session);

            // Task 6b: Count in stock
            countProductsInStock(session);

            // Task 6c: Count by description
            countProductsByDescription(session);

            // Task 6d: Min/Max price
            findMinMaxPrice(session);

            // Task 7: Group by description
            groupProductsByDescription(session);

            // Task 8: Price range filter
            filterProductsByPriceRange(session, 20.0, 100.0);

            // Task 9a-d: LIKE queries
            findProductsStartingWith(session, "D");
            findProductsEndingWith(session, "p");
            findProductsContaining(session, "Desk");
            findProductsByNameLength(session, 5);

        } finally {
            session.close();
            factory.close();
        }
    }

    // Task 3a
    public static void sortProductsByPriceAscending(Session session) {
        List<Product> products = session.createQuery(
            "FROM Product p ORDER BY p.price ASC", Product.class).list();
        System.out.println("\n=== Products Sorted by Price (Ascending) ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    // Task 3b
    public static void sortProductsByPriceDescending(Session session) {
        List<Product> products = session.createQuery(
            "FROM Product p ORDER BY p.price DESC", Product.class).list();
        System.out.println("\n=== Products Sorted by Price (Descending) ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    // Task 4
    public static void sortProductsByQuantityDescending(Session session) {
        List<Product> products = session.createQuery(
            "FROM Product p ORDER BY p.quantity DESC", Product.class).list();
        System.out.println("\n=== Products Sorted by Quantity (Highest First) ===");
        products.forEach(p -> System.out.println(p.getName() + " - Quantity: " + p.getQuantity()));
    }

    // Task 5a
    public static void getFirstThreeProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product p", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);
        System.out.println("\n=== First 3 Products ===");
        query.list().forEach(System.out::println);
    }

    // Task 5b
    public static void getNextThreeProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product p", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);
        System.out.println("\n=== Next 3 Products ===");
        query.list().forEach(System.out::println);
    }

    // Task 5c
    public static void getPaginatedProducts(Session session, int pageNumber, int pageSize) {
        Query<Product> query = session.createQuery("FROM Product p", Product.class);
        query.setFirstResult((pageNumber - 1) * pageSize);
        query.setMaxResults(pageSize);
        System.out.println("\n=== Page " + pageNumber + " (Size: " + pageSize + ") ===");
        query.list().forEach(System.out::println);
    }

    // Task 6a
    public static void countTotalProducts(Session session) {
        Long count = session.createQuery(
            "SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        System.out.println("\n=== Total Products: " + count + " ===");
    }

    // Task 6b
    public static void countProductsInStock(Session session) {
        Long count = session.createQuery(
            "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class).uniqueResult();
        System.out.println("\n=== Products in Stock: " + count + " ===");
    }

    // Task 6c
    public static void countProductsByDescription(Session session) {
        List<Object[]> results = session.createQuery(
            "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
            Object[].class).list();
        System.out.println("\n=== Products Grouped by Description ===");
        results.forEach(r -> System.out.println(r[0] + ": " + r[1] + " products"));
    }

    // Task 6d
    public static void findMinMaxPrice(Session session) {
        Object[] result = session.createQuery(
            "SELECT MIN(p.price), MAX(p.price) FROM Product p",
            Object[].class).uniqueResult();
        System.out.println("\n=== Price Range ===");
        System.out.println("Minimum Price: $" + result[0]);
        System.out.println("Maximum Price: $" + result[1]);
    }

    // Task 7
    public static void groupProductsByDescription(Session session) {
        List<Object[]> results = session.createQuery(
            "SELECT p.description, COUNT(p), AVG(p.price), SUM(p.quantity) " +
            "FROM Product p GROUP BY p.description", Object[].class).list();
        System.out.println("\n=== Product Statistics by Category ===");
        for (Object[] r : results) {
            System.out.println(r[0] + ":");
            System.out.println("  Count: " + r[1]);
            System.out.printf("  Avg Price: $%.2f%n", r[2]);
            System.out.println("  Total Quantity: " + r[3]);
        }
    }

    // Task 8
    public static void filterProductsByPriceRange(Session session, double min, double max) {
        List<Product> products = session.createQuery(
            "FROM Product p WHERE p.price BETWEEN :min AND :max", Product.class)
            .setParameter("min", min)
            .setParameter("max", max)
            .list();
        System.out.println("\n=== Products Between $" + min + " and $" + max + " ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    // Task 9a
    public static void findProductsStartingWith(Session session, String prefix) {
        List<Product> products = session.createQuery(
            "FROM Product p WHERE p.name LIKE :pattern", Product.class)
            .setParameter("pattern", prefix + "%").list();
        System.out.println("\n=== Products Starting with '" + prefix + "' ===");
        products.forEach(p -> System.out.println(p.getName()));
    }

    // Task 9b
    public static void findProductsEndingWith(Session session, String suffix) {
        List<Product> products = session.createQuery(
            "FROM Product p WHERE p.name LIKE :pattern", Product.class)
            .setParameter("pattern", "%" + suffix).list();
        System.out.println("\n=== Products Ending with '" + suffix + "' ===");
        products.forEach(p -> System.out.println(p.getName()));
    }

    // Task 9c
    public static void findProductsContaining(Session session, String substring) {
        List<Product> products = session.createQuery(
            "FROM Product p WHERE p.name LIKE :pattern", Product.class)
            .setParameter("pattern", "%" + substring + "%").list();
        System.out.println("\n=== Products Containing '" + substring + "' ===");
        products.forEach(p -> System.out.println(p.getName()));
    }

    // Task 9d
    public static void findProductsByNameLength(Session session, int length) {
        List<Product> products = session.createQuery(
            "FROM Product p WHERE LENGTH(p.name) = :length", Product.class)
            .setParameter("length", length).list();
        System.out.println("\n=== Products with Name Length " + length + " ===");
        products.forEach(p -> System.out.println(p.getName() + " (Length: " + p.getName().length() + ")"));
    }
}
