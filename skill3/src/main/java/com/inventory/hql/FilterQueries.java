package com.inventory.hql;

import org.hibernate.Session;
import org.hibernate.query.Query;
import com.inventory.entity.Product;

public class FilterQueries {

    public static void filterByPriceRange(Session session, double min, double max) {
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.price BETWEEN :min AND :max", Product.class);
        query.setParameter("min", min);
        query.setParameter("max", max);
        System.out.println("\n=== Products priced between $" + min + " and $" + max + " ===");
        query.list().forEach(System.out::println);
    }

    public static void filterByCategory(Session session, String category) {
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.description = :cat", Product.class);
        query.setParameter("cat", category);
        System.out.println("\n=== Products in category: " + category + " ===");
        query.list().forEach(System.out::println);
    }

    public static void filterOutOfStock(Session session) {
        Query<Product> query = session.createQuery(
            "FROM Product p WHERE p.quantity = 0", Product.class);
        System.out.println("\n=== Out of Stock Products ===");
        query.list().forEach(System.out::println);
    }
}
