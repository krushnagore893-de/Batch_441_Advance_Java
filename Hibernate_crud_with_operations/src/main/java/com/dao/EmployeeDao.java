package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;

public class EmployeeDao {

	public String InsertData(Employee e) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

//		ss.save(e);
		ss.persist(e);
		tr.commit();
		ss.close();
		sf.close();

		return "Inserted ... !";

	}
	
	public Employee GetData(int id) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();

		Employee emp = ss.get(Employee.class, id);

		if (emp != null) {
		    System.out.println("Employee Get Successfully!");
		} else {
		    System.out.println("Employee Not Found!");
		}

		ss.close();
		sf.close();
        
		return emp;

	}
	
	public String UpdateData(Employee e) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Employee emp = ss.get(Employee.class, e.getEmpId());

		emp.setName(e.getName());
		emp.setCity(e.getCity());
		emp.setExp(e.getExp());

		ss.merge(e);
		tr.commit();
		ss.close();
		sf.close();

		return "updated  ... !";

	}
	

	public String deleteData(int id) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Employee e = ss.get(Employee.class, id);
		ss.remove(e);
		tr.commit();
		ss.close();

		return "deleted ... !";

	}
	


}
