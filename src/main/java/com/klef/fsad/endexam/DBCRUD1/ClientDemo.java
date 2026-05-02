package com.klef.fsad.endexam.DBCRUD1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Shipment.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Shipment s1 = new Shipment("Order3", "Shipped", new Date());
        Shipment s2 = new Shipment("Order4", "Delivered", new Date());

        session.save(s1);
        session.save(s2);

        System.out.println("2 Records Inserted");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        int deleteId = 1;   

        Query q = session.createQuery("delete from Shipment where id = :id");
        q.setParameter("id", deleteId);

        int result = q.executeUpdate();

        if(result > 0)
            System.out.println("Record Deleted (ID: " + deleteId + ")");
        else
            System.out.println("Record Not Found");

        tx2.commit();

        session.close();
        sf.close();
    }
}