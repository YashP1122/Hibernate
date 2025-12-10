package com.kodnest.Hibernate.StudentManagementSystem;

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
	static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    static Scanner scanner = new Scanner(System.in);
	public static void main( String[] args )
    {
		while(true) {
			System.out.println("Student Management System");
			System.out.println("Press 1 -> Add Employee");
			System.out.println("Press 2 -> Get Employee");
			System.out.println("Press 3 -> Update Employee");
			System.out.println("Press 4 -> Delete Employee");
			System.out.println("Press Other -> Exit");
			int ch = scanner.nextInt();
			switch(ch) { 
				case 1: addEmployee();
					break;
				case 2: getEmployee();
					break;
				case 3: updateEmployee();
					break;
				case 4: deleteEmployee();
					break;
				default: {
					System.out.println("Thank you. Visit again.");
					factory.close();
					scanner.close();
					return;
				}
			}
		}
    }

	//Adding Employee methods
	static void addEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter name, email and marks");
		Student student = new Student(scanner.next(), scanner.next(), scanner.nextInt());
		session.persist(student);
		System.out.println("Successfully Added");
		transaction.commit();
		session.close();
	}
	
	
	static void getEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter ID");
		int id = scanner.nextInt();
		Student obj = session.get(Student.class, id);
		if(obj != null) {
			System.out.println(obj);
		} else {
			System.out.println("Student with ID: "+id+" does not exist.");
		}
	}
	
	static void updateEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter ID to update");
		int id = scanner.nextInt();
		Student obj = session.get(Student.class, id);
		if(obj != null) {
			System.out.println("Name Updation -> 1");
			System.out.println("Email Updation -> 2");
			System.out.println("Marks Updation -> 3");
			int choice = scanner.nextInt();
			switch(choice) {
				case 1: {
					System.out.println("Enter New Name");
					String name = scanner.next();
					obj.setName(name);
					session.persist(obj);
					System.out.println("Successfully Updated Name");
					break;
				}
				case 2: {
					System.out.println("Enter New Email");
					String email = scanner.next();
					obj.setEmail(email);
					session.persist(obj);
					System.out.println("Successfully Updated Email");
					break;
				}
				case 3: {
					System.out.println("Enter New Marks");
					int marks = scanner.nextInt();
					obj.setMarks(marks);
					session.persist(obj);
					System.out.println("Successfully Updated Markss");
					break;
				}
				default :
					System.out.println("Wrong Choice");
					break;
			}
		} else {
			System.out.println("Student with ID: "+id+" does not exist");
		}
		transaction.commit();
		session.close();
	}
	
	static void deleteEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter ID");
		int id = scanner.nextInt();
		Student obj = session.get(Student.class, id);
		if(obj != null) {
			session.remove(obj);
			System.out.println("Successfully Deleted");
		} else {
			System.out.println("Student with ID: "+id+" does not exist.");
		}
		transaction.commit();
		session.close();
	}
	
}
