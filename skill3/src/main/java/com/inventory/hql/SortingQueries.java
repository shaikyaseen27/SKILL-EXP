package com.inventory.hql;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.inventory.entity.Product;

public class SortingQueries {

    public static void sortByPriceAscending(Session session) {
        Query<Product> query = session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);
        System.out.println("\n=== Products Sorted by Price (Ascending) ===");
        query.list().forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    public static void sortByPriceDescending(Session session) {
        Query<Product> query = session.createQuery("FROM Product p ORDER BY p.price DESC", Product.class);
        System.out.println("\n=== Products Sorted by Price (Descending) ===");
        query.list().forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
    }

    public static void sortByQuantityDescending(Session session) {
        Query<Product> query = session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class);
        System.out.println("\n=== Products Sorted by Quantity (Highest First) ===");
        query.list().forEach(p -> System.out.println(p.getName() + " - Quantity: " + p.getQuantity()));
    }
}
