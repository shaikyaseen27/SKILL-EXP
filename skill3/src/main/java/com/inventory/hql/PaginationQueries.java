package com.inventory.hql;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.inventory.entity.Product;

public class PaginationQueries {

    public static void getFirstThreeProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product p", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);
        System.out.println("\n=== First 3 Products ===");
        query.list().forEach(System.out::println);
    }

    public static void getNextThreeProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product p", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);
        System.out.println("\n=== Next 3 Products ===");
        query.list().forEach(System.out::println);
    }

    public static void getPaginatedProducts(Session session, int pageNumber, int pageSize) {
        Query<Product> query = session.createQuery("FROM Product p", Product.class);
        query.setFirstResult((pageNumber - 1) * pageSize);
        query.setMaxResults(pageSize);
        System.out.println("\n=== Page " + pageNumber + " (size=" + pageSize + ") ===");
        query.list().forEach(System.out::println);
    }
}
