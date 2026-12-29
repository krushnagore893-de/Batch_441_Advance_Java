package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.transaction.Transaction;

public class DeleteData {

	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);
		
		SessionFactory sf =  cfg.buildSessionFactory();
		Session ss = sf.openSession();
		
 		org.hibernate.Transaction tr = ss.beginTransaction();
 		int id = 123;
 		Employee e = ss.get(Employee.class, id);
 		
 		ss.remove(e);
 		System.out.println("Delete Data.....!");
 		tr.commit();
 		ss.close();
		
	}
}
