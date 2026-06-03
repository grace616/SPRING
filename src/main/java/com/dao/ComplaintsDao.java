package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.Utils.HibernateUtils;
import com.model.Complaints;

public class ComplaintsDao {
	
	
	public void saveComplaints(Complaints complaints) {
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session currentSession = sessionFactory.openSession();
		currentSession.beginTransaction();
		ResidentDao dao = new ResidentDao();
		int residentByEmail = dao.findResidentByEmail(complaints.getEmail());
		currentSession.persist(complaints);  
		
		currentSession.getTransaction().commit();
		
	}

}
