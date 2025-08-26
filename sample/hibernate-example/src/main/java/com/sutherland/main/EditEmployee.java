package com.sutherland.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.sutherland.entity.Employee;

public class EditEmployee {
	public static void main(String[]args) {
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tran = session.beginTransaction();
       Employee empl = session.get(Employee.class,3456);
       empl.setEmpName("hanan");
      // session.save(empl);// change its name
       session.remove(empl);// to remove it
       
       tran.commit();
       session.close();
       factory.close();
}
	}
