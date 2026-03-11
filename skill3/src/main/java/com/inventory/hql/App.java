package com.inventory.hql;

import org.hibernate.Session;
import com.inventory.util.HibernateUtil;

public class App {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        ProductDataLoader.loadSampleProducts(session);

        SortingQueries.sortByPriceAscending(session);
        SortingQueries.sortByPriceDescending(session);
        SortingQueries.sortByQuantityDescending(session);

        PaginationQueries.getFirstThreeProducts(session);
        PaginationQueries.getNextThreeProducts(session);
        PaginationQueries.getPaginatedProducts(session, 2, 3);

        FilterQueries.filterByPriceRange(session, 10.0, 100.0);
        FilterQueries.filterByCategory(session, "Electronics");
        FilterQueries.filterOutOfStock(session);

        AggregateQueries.showAggregates(session);

        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
