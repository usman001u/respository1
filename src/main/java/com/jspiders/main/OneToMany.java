package com.jspiders.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class OneToMany {
    private static SessionFactory sessionFactory = null;

    static { //Static blocks should be executed only once
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        sessionFactory = configuration.buildSessionFactory();
    }
    public static void addaudiandshows() {

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        System.out.println("Creating Auditorium");
        Audi a1 = new Audi();
        a1.setAudi_name("Audi-20");
        a1.setSeatrows(20);
        a1.setSeatcolumns(50);

        System.out.println("Creating Show-1");
        Shows s1 = new Shows();
        s1.setShowTime(LocalDate.now());
        s1.setEndTime(LocalDate.now());
        s1.setStatus("AVALIABLE");

        System.out.println("Creating Show-2");
        Shows s2 = new Shows();
        s2.setShowTime(LocalDate.now());
        s2.setEndTime(LocalDate.now());
        s2.setStatus("AVALIABLE");

        System.out.println("Creating Show-3");
        Shows s3 = new Shows();
        s3.setShowTime(LocalDate.now());
        s3.setEndTime(LocalDate.now());
        s3.setStatus("AVALIABLE");

        System.out.println("Linking Audi to Shows");//---> Main
        a1.getShows().add(s1);
        a1.getShows().add(s2);
        a1.getShows().add(s3);

        System.out.println("Save Audi");
        session.persist(a1);

        transaction.commit();
        session.close();
    }
    public static void addshows(Long Audi_id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        System.out.println("Creating Show");
        Shows s1 = new Shows();
        s1.setShowTime(LocalDate.now());
        s1.setEndTime(LocalDate.now());
        s1.setStatus("UNAVALIABLE");

        Audi a1=session.find(Audi.class, Audi_id);//----> Find the id in auditorium
        System.out.println("Linking Show to Audi");
        a1.getShows().add(s1);//-----> Linking to arraylists add() method
        session.persist(a1);
        transaction.commit();
        session.close();
    }

    public static void getshowbyAudi(Long Audi_id){
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Audi a1=session.find(Audi.class, Audi_id);
        List<Shows> shows=a1.getShows();//-----> Samaj Idhar Baat kuu a1.Getshows karko, then store karin hame list mai(Shows ke)!
        System.out.println("===============SHOW DETAILS=========");
        for(int i=0;i<shows.size()-1;i++){
            System.out.println(shows.get(i).getId());//--> then direct use karin hame..
            System.out.println(shows.get(i).getShowTime());
            System.out.println(shows.get(i).getEndTime());
            System.out.println(shows.get(i).getStatus());
        }
        transaction.commit();
        session.close();

    }

    public static void deleteAudi(Long Audi_id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
       Audi audi= session.find(Audi.class, Audi_id);
       session.remove(audi);
       transaction.commit();
       session.close();
    }
    public static void deleteShows(Long id,Long Audi_id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Audi audi= session.find(Audi.class, Audi_id);
        List<Shows> shows=audi.getShows();
        for(int i=0;i<shows.size()-1;i++){
            if(shows.get(i).getId()==id){
                shows.remove(i);
                session.remove(shows.get(i));
            }
        }
        session.merge(audi);
        transaction.commit();
        System.out.println("shows with the given id deleted"+id);
        session.close();
    }

    public static void main(String[] args) {
       //addaudiandshows();
        getshowbyAudi(2l);
       // addshows(1l);
       // deleteAudi(3l);
        //deleteShows(3l,2l);//-->Problem
        sessionFactory.close();
    }
}