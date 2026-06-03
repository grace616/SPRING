package com.Utils;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.model.Complaints;
import com.model.Resident;

public class HibernateUtils {
	
	public static SessionFactory sessionFactory =null;
	
	public static SessionFactory getSessionFactory() {
		if(sessionFactory==null) {
			Configuration config = new Configuration();
			config.configure("hibernate.cfg.xml");
			config.addAnnotatedClass(Resident.class);
			config.addAnnotatedClass(Complaints.class);
			
			sessionFactory = config.buildSessionFactory();
		}
		return sessionFactory;
	}

}
