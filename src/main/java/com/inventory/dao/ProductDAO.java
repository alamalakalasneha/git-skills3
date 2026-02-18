package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProductDAO {

    // SAVE
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(product);

        tx.commit();
        session.close();
    }

    // HQL SELECT
    public void getAllProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("FROM Product", Product.class).list();

        for (Product p : list) {
            System.out.println(p);
        }

        session.close();
    }

    // HQL UPDATE
    public void updateProductPrice(Long id, Double newPrice) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Query query = session.createQuery(
                "UPDATE Product SET price = :price WHERE id = :id");

        query.setParameter("price", newPrice);
        query.setParameter("id", id);

        query.executeUpdate();

        tx.commit();
        session.close();
    }

    // HQL DELETE
    public void deleteProductById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Query query = session.createQuery(
                "DELETE FROM Product WHERE id = :id");

        query.setParameter("id", id);

        query.executeUpdate();

        tx.commit();
        session.close();
    }
}

