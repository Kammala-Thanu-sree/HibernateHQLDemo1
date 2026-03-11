package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Payment p = new Payment();
        p.setName("Thanusree");
        p.setAmount(5000);
        p.setDate(new Date());
        p.setStatus("Completed");

        session.save(p);

        System.out.println("Payment Inserted");

        tx.commit();

        Transaction tx2=session.beginTransaction();
        Query<?> q = session.createQuery("delete from Payment where id=:pid");
       
        
        q.setParameter("pid",1);

        int n=q.executeUpdate();

        if(n>0)
            System.out.println("Record Deleted");
        else
            System.out.println("Record Not Found");

        tx2.commit();

        session.close();
        sf.close();
    }
}