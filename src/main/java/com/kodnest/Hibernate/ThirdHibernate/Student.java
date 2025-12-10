package com.kodnest.Hibernate.ThirdHibernate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Student {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		int id;
		
		@Column
		String name;
		
		@Column
		int marks;
		
		@Column
		String email;
		
		@Override
		public String toString() {
			return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", email=" + email + "]";
		}

		public Student(String name, int marks, String email) {
			super();
			this.name = name;
			this.marks = marks;
			this.email = email;
		}

		public Student(int id, String name, int marks, String email) {
			super();
			this.id = id;
			this.name = name;
			this.marks = marks;
			this.email = email;
		}

		public Student() {
			super();
		}
		
		
}
