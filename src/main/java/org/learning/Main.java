package org.learning;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setsId(3);
        s1.setsName("Aditya");
        s1.setTechStack("Python");

        // Hibernate Saving s1 to db

        Configuration config = new Configuration();
        config.addAnnotatedClass(Student.class);
        config.configure();

        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

//        session.persist(s1);       used to post data
//
//         To get data from postgres
//        Student s = session.find(Student.class,1);
//        System.out.println(s);

        session.merge(s1);      // To update
        transaction.commit();



        session.close();
        factory.close();
    }
}