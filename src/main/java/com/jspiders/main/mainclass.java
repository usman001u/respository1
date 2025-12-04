package com.jspiders.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class mainclass {
    private static SessionFactory sessionFactory = null;
    static { //Static blocks should be executed only once
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        sessionFactory = configuration.buildSessionFactory();
    }
//----------------------------------------------------------------------------------------

       public static void Add() {
            Session session = sessionFactory.openSession();
            Transaction transaction = session.beginTransaction();
            Audi audi = new Audi();//Using java objects
            audi.setAudi_name("Audi");
            audi.setSeatcolumns(30);
            audi.setSeatrows(18);
            //audi.setAddress(Audi_Address);

           Audi_Address audi_address = new Audi_Address();
           audi_address.setArea("Hsr");
           audi_address.setCity("mglore");
           audi_address.setStreet("Street-5");

           audi.setAddress(audi_address);
           session.persist(audi); //----> Save!
           transaction.commit();
           session.close();
    }

    public static void find(Long id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
//        Audi audi=new Audi();
        Audi audi=session.find(Audi.class, 1);
        System.out.println("Audi-ID:"+audi.getAudi_id());
        System.out.println("Audi-Name:"+audi.getAudi_name());
        System.out.println("Audi-Seatrows:"+audi.getSeatrows());
        System.out.println("Audi-SeatColumns:"+audi.getSeatcolumns());
        //System.out.println("Audi-Address:"+audi.getAddress());
        //System.out.println(audi);// -->Instead of doing all these we use to string method
        System.out.println("----------------------------------");
        System.out.println("Audi-Address-ID:"+audi.getAddress().getAddress_id());
        System.out.println("Audi-Address-City:"+audi.getAddress().getCity());
        System.out.println("Audi-Address-Area:"+audi.getAddress().getArea());
        System.out.println("Audi-Address-Street:"+audi.getAddress().getStreet());
        System.out.println("----------------------------------");
        System.out.println("----------------------------------");

        Audi_Address aad=session.find(Audi_Address.class, id);
        System.out.println("Audi-Address-ID:"+aad.getAddress_id());
        System.out.println("Audi-Address-City:"+aad.getCity());
        System.out.println("Audi-Address-Area:"+aad.getArea());
        System.out.println("Audi-Address-Street:"+aad.getStreet());
        System.out.println("------------------------------------");
        System.out.println("AudiId:"+aad.getAudi().getAudi_id());
        System.out.println("Audi_Name:"+aad.getAudi().getAudi_name());
        System.out.println("Audi_SeatColumns:"+aad.getAudi().getSeatcolumns());
        System.out.println("Audi_SeatRows:"+aad.getAudi().getSeatrows());
        System.out.println("Audi-Address-ID:"+aad.getAudi().getAddress().getAddress_id());
        transaction.commit();
        session.close();
    }


    public static void main(String[] args)
    {
        Add();
        //find(1L);
        //Close Session Factoryy!
        sessionFactory.close();
    }

    }
