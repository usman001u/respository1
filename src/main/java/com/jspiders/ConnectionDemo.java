package com.jspiders;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConnectionDemo {
    public static void main(String[] args) {

        System.out.println("step-1:Load the configuration file");//-->1
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        System.out.println("step-2:Create a sessionFactory and build it");//-->2
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        System.out.println("step-3:create session");//-->3
        Session session = sessionFactory.openSession();

        System.out.println("step-4:beginTransaction");//-->4
        session.beginTransaction();

        //LOGICS
        System.out.println("step-5:Execute Logics");

        System.out.println("step-6:close session");
        session.close();

        System.out.println("step-7:close heavy object(SessionFactory");
        sessionFactory.close();


    }
}
