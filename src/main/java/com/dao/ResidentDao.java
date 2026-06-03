package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.SelectionQuery;

import com.Utils.HibernateUtils;
import com.model.Resident;

public class ResidentDao{
	
	public Resident findResident(int residentId) {
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session currentSession = sessionFactory.openSession();
		
		Resident resident = currentSession.find(Resident.class,residentId); 
		return resident;
		
	}
	
	public int findResidentByEmail(String email) {
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		Session currentSession = sessionFactory.openSession();
		
		SelectionQuery<Resident> selectionQuery = currentSession.createSelectionQuery("select r from Resident r where r.email=:email",Resident.class);
		selectionQuery.setParameter("email", email);
		List<Resident> list = selectionQuery.list();
		Integer residentId = list.get(0).getResidentId();
 		
 		return residentId;
 		
	
		
		
	}
}
