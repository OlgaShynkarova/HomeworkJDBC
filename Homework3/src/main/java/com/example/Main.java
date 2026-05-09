package com.example;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal(5, "Dog", true);

        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();
        session.persist(animal);
        session.getTransaction().commit();
        session.close();
//        factory.close();
        System.out.println("Таблиця створена, запис додано!");
    }
}