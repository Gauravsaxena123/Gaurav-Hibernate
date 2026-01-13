package com.gaurav.main;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import com.gaurav.entity.Employee;

public class EmployeeRunner {

	public static void main(String[] args) {
		
		
		
		Employee emp = new Employee("Mani","Male",95000);
		
//		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
//		SessionFactory sessionfactory=cfg.buildSessionFactory();

		
//		StandardServiceRegistry ssr  = new  StandardServiceRegistryBuilder().configure().build();
//		Metadata metadata = new MetadataSources(ssr).getMetadataBuilder().build();
//		SessionFactory sessionFactory = metadata.buildSessionFactory();
		
	
		SessionFactory sessionFactory = new MetadataSources(new  StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build()).getMetadataBuilder().build().buildSessionFactory();
		
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		
		session.persist(emp);
		tx.commit();
		
//		Employee employee =  session.find(Employee.class, 15);
//		System.out.println(employee);
		
//		Employee employee = new Employee();
//		  session.load(employee, 3);
//		System.out.println(employee);
//		
		
		
		


	}

}
