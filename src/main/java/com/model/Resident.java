package com.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Resident")
public class Resident {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer residentId;
	
	private String name;
	
	private String password;
	
	private String email;
	
	private long phoneNumber;
	
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy ="resident" )
	private List<Complaints> complaints;


	public Integer getResidentId() {
		return residentId;
	}


	public void setResidentId(Integer residentId) {
		this.residentId = residentId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public long getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}



	public Resident() {
		super();
	}
	
	




	public Resident(Integer residentId, String name, String password, String email, long phoneNumber,
			List<Complaints> complaints) {
		super();
		this.residentId = residentId;
		this.name = name;
		this.password = password;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.complaints = complaints;
	}


	public List<Complaints> getComplaints() {
		return complaints;
	}


	public void setComplaints(List<Complaints> complaints) {
		this.complaints = complaints;
	}


	@Override
	public String toString() {
		return "Resident [residentId=" + residentId + ", name=" + name + ", password=" + password + ", email=" + email
				+ ", phoneNumber=" + phoneNumber + "]";
	}
	
	
	
	
	
	
	
	
	

}
