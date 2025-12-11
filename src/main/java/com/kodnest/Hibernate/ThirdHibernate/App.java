package com.kodnest.Hibernate.ThirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
    	//scanner class
    	Scanner scanner = new Scanner(System.in);
    	
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	System.out.println("Enter ID to delete");
    	Student obj = session.get(Student.class,scanner.nextInt());
    	if(obj != null) {
    		session.remove(obj);
    		System.out.println("Deletion Successfull");
    	} else {
    		System.out.println("No such student found");
    	}
    	
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
