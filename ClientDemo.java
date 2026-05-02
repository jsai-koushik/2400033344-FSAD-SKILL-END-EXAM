// ClientDemo.java
package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Shipment.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        
        Shipment s = new Shipment(101, "Laptop", new Date(), "Shipped", "Hyderabad", "Chennai");
        session.save(s);

        tx.commit();
        System.out.println("Record Inserted Successfully");

        
        Transaction tx2 = session.beginTransaction();

        Query q = session.createQuery("delete from Shipment where id=:sid");
        q.setParameter("sid", 101);

        int n = q.executeUpdate();

        tx2.commit();

        System.out.println(n + " Record Deleted");

        session.close();
        sf.close();
    }
}