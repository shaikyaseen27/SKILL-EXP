package com.inventory.main;

import org.hibernate.Session;
import com.inventory.hql.HQLQueries;
import com.inventory.hql.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class App {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        ProductDataLoader.loadSampleProducts(session);
        HQLQueries.sortByPriceAsc(session);
        HQLQueries.sortByPriceDesc(session);
        HQLQueries.sortByQuantityDesc(session);
        HQLQueries.getFirstThree(session);
        HQLQueries.getNextThree(session);
        HQLQueries.getPaginated(session, 2, 3);
        HQLQueries.aggregates(session);
        HQLQueries.filterInStock(session);
        session.close();
        HibernateUtil.shutdown();
    }
}
