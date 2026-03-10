package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		Configuration cfg = new Configuration().configure();
		cfg.addAnnotatedClass(Payment.class);

		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();

		Transaction tx = session.beginTransaction();

		// Insert Record 1
		Payment p1 = new Payment("sree", new Date(), "Completed", 2500.0);
		session.persist(p1);

		// Insert Record 2
		Payment p2 = new Payment("thanu", new Date(), "Pending", 1500.0);
		session.persist(p2);
		
		Payment p3 = new Payment("Bhavana", new Date(), "Pending", 1500.0);
		session.persist(p3);
		
		Payment p4 = new Payment("Neha", new Date(), "Pending", 1500.0);
		session.persist(p4);

		tx.commit();

		System.out.println("4 Payments Inserted Successfully");

		// Delete using HQL
		session.beginTransaction();

		Query<?> q = session.createQuery("delete from Payment where id=:pid");
		q.setParameter("pid", 1);

		int result = q.executeUpdate();

		session.getTransaction().commit();

		System.out.println("Deleted Rows : " + result);

		session.close();
		factory.close();
	}
}