package com.radhey.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.radhey.entity.Employee;

public class Main {
	public static Session getSession() {
//		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure().build();
//		Metadata metadata = new MetadataSources(ssr).getMetadataBuilder().build();
//		SessionFactory sessionFactory = metadata.buildSessionFactory();
//		return sessionFactory.openSession();
		
//		Method Chaining
		return new MetadataSources(new StandardServiceRegistryBuilder().configure().build()).getMetadataBuilder().build().buildSessionFactory().openSession();
		
	}
	
	public static void main(String[] args) {
		System.out.println("Hare Krishna");
		Employee emp = new Employee("Goverdhan","male",210000,"India");
		
		System.out.println(emp);
		
		Session session = getSession();
		Transaction transaction = session.beginTransaction();
		session.persist(emp);
		transaction.commit();
		
		 session.close();
		System.out.println("Hare Ram");
	}

}
