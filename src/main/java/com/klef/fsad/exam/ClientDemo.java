package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
public static void main(String[] args)
{

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");
cfg.addAnnotatedClass(Payment.class);

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

// Insert Record
Payment p = new Payment();
p.setId(1);
p.setName("Kamesh");
p.setDate("10-03-2026");
p.setStatus("Success");
p.setAmount(5000);

session.save(p);

tx.commit();


// Delete using HQL Named Parameter
session.beginTransaction();

Query q = session.createQuery("delete from Payment where id=:pid");
q.setParameter("pid",1);

int res = q.executeUpdate();

System.out.println("Deleted Records = "+res);

session.getTransaction().commit();

session.close();
sf.close();

}
}