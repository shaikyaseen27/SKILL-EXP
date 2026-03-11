package com.inventory.hql;

import java.util.List;
import org.hibernate.Session;
import com.inventory.entity.Product;

public class HQLQueries {

    public static void sortByPriceAsc(Session session) {
        List<Product> products = session
            .createQuery("FROM Product p ORDER BY p.price ASC", Product.class).list();
        System.out.println("\n=== Products Sorted by Price (Ascending) ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    public static void sortByPriceDesc(Session session) {
        List<Product> products = session
            .createQuery("FROM Product p ORDER BY p.price DESC", Product.class).list();
        System.out.println("\n=== Products Sorted by Price (Descending) ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    public static void sortByQuantityDesc(Session session) {
        List<Product> products = session
            .createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class).list();
        System.out.println("\n=== Products Sorted by Quantity (Highest First) ===");
        products.forEach(p -> System.out.println(p.getName() + " - Quantity: " + p.getQuantity()));
    }

    public static void getFirstThree(Session session) {
        List<Product> products = session
            .createQuery("FROM Product p", Product.class)
            .setFirstResult(0).setMaxResults(3).list();
        System.out.println("\n=== First 3 Products ===");
        products.forEach(System.out::println);
    }

    public static void getNextThree(Session session) {
        List<Product> products = session
            .createQuery("FROM Product p", Product.class)
            .setFirstResult(3).setMaxResults(3).list();
        System.out.println("\n=== Next 3 Products ===");
        products.forEach(System.out::println);
    }

    public static void getPaginated(Session session, int pageNumber, int pageSize) {
        List<Product> products = session
            .createQuery("FROM Product p", Product.class)
            .setFirstResult((pageNumber - 1) * pageSize)
            .setMaxResults(pageSize).list();
        System.out.println("\n=== Page " + pageNumber + " (size=" + pageSize + ") ===");
        products.forEach(System.out::println);
    }

    public static void aggregates(Session session) {
        Object[] result = (Object[]) session
            .createQuery("SELECT COUNT(p), AVG(p.price), MIN(p.price), MAX(p.price) FROM Product p")
            .uniqueResult();
        System.out.println("\n=== Aggregates ===");
        System.out.println("Count: " + result[0] + "  Avg: $" + result[1]
            + "  Min: $" + result[2] + "  Max: $" + result[3]);
    }

    public static void filterInStock(Session session) {
        List<Product> products = session
            .createQuery("FROM Product p WHERE p.quantity > 0", Product.class).list();
        System.out.println("\n=== In-Stock Products ===");
        products.forEach(System.out::println);
    }
}
