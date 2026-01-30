package com.kodnest.Hibernatefirstproject;



import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       System.out.println("Enter name, gender, and salary of Employee");
       Scanner sc = new Scanner(System.in);
       Employee emp = new Employee(sc.next(), sc.next(), sc.nextInt());
       
       //Step-1
       Configuration conf = new Configuration().configure("hibernate.cfg.xml");
       
       //Step-2
       SessionFactory factory = conf.buildSessionFactory();
       
       //Step-3
       Session session = factory.openSession();
       
       //Step-4
       Transaction transaction = session.beginTransaction();
       
       //Step-5
       session.persist(emp);
       
       //Step-6
       transaction.commit();
       
       //Step-7
       session.close();
       factory.close();
    }
}
