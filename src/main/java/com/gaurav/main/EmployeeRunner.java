package com.gaurav.main;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.gaurav.entity.Employee;

public class EmployeeRunner {

	public static void main(String[] args) {
		
		
		
		Employee emp = new Employee(1,"Shyam","Male",95000);
		
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionfactory=cfg.buildSessionFactory();
		Session session=sessionfactory.openSession();
		Transaction tx=session.beginTransaction();
		session.persist(emp);
		tx.commit();
		
		


	}

}
