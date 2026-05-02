package com.klef.fsad.hibernate_demo;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // -------- INSERT --------
        Session session1 = factory.openSession();
        Transaction tx1 = session1.beginTransaction();

        CustomerAccount ca = new CustomerAccount(
                "Siva",
                "New Account",
                new Date(),
                "ACTIVE"
        );

        session1.save(ca);

        tx1.commit();
        session1.close();

        System.out.println("Record Inserted Successfully!");

        // -------- UPDATE --------
//        Session session2 = factory.openSession();
//        Transaction tx2 = session2.beginTransaction();
//
//        int id = 1;  // change ID as needed
//
//        CustomerAccount obj = session2.get(CustomerAccount.class, id);
//
//        if(obj != null) 
//        {
//            obj.setName("Updated Name");
//            obj.setStatus("INACTIVE");
//
//            session2.update(obj);
//            System.out.println("Record Updated Successfully!");
//        }
//        else 
//        {
//            System.out.println("Record Not Found!");
//        }
//
//        tx2.commit();
//        session2.close();

        factory.close();
    }
}