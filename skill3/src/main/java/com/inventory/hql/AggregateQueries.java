package com.inventory.hql;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class AggregateQueries {

    public static void showAggregates(Session session) {
        System.out.println("\n=== Aggregate Functions ===");

        Long count = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        System.out.println("Total products: " + count);

        Double avg = session.createQuery("SELECT AVG(p.price) FROM Product p", Double.class).uniqueResult();
        System.out.printf("Average price: $%.2f%n", avg);

        Double max = session.createQuery("SELECT MAX(p.price) FROM Product p", Double.class).uniqueResult();
        System.out.println("Max price: $" + max);

        Double min = session.createQuery("SELECT MIN(p.price) FROM Product p", Double.class).uniqueResult();
        System.out.println("Min price: $" + min);

        Double sum = session.createQuery("SELECT SUM(p.price) FROM Product p", Double.class).uniqueResult();
        System.out.printf("Total inventory value: $%.2f%n", sum);
    }
}
