
package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Product;

public class ProductDao {

    public void insertProductData(Product p) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Product.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        ss.persist(p);

        tr.commit();

        ss.close();
        sf.close();
    }

    public Product getProductData(int id) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Product.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Product p = ss.get(Product.class, id);

        ss.close();
        sf.close();

        return p;
    }

   

    // UPDATE
    public void updateProductData(Product p) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Product.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        ss.merge(p);

        tr.commit();

        ss.close();
        sf.close();
    }

    // DELETE
    public void deleteProductData(int id) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Product.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        Product p = ss.get(Product.class, id);

        if (p != null) {
            ss.remove(p);
        }

        tr.commit();

        ss.close();
        sf.close();
    }
}
