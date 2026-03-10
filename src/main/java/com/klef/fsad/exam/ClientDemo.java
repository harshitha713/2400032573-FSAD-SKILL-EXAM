package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Records
        Booking b1 = new Booking(1,"Harshitha","2026-03-10","Confirmed","Hyderabad");
        Booking b2 = new Booking(2,"Rahul","2026-03-11","Pending","Chennai");

        session.save(b1);
        session.save(b2);

        tx.commit();

        // HQL Query (View All Records)
        Query q = session.createQuery("from Booking");

        List<Booking> list = q.list();

        for(Booking b : list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus()+" "+b.getLocation());
        }

        session.close();
        sf.close();
    }
}