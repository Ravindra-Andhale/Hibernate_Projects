package com.hms.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;


@Entity
public class Doctor {

	@Id
	private int id;
	private String name;
	private String speciality;
	private double salary;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private List<Patient>  patients;
	
	public Doctor() {
		// TODO Auto-generated constructor stub
	}

	

	public Doctor(int id, String name, String speciality, double salary, List<Patient> patients) {
		super();
		this.id = id;
		this.name = name;
		this.speciality = speciality;
		this.salary = salary;
		this.patients = patients;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpeciality() {
		return speciality;
	}

	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}



	public List<Patient> getPatients() {
		return patients;
	}



	public void setPatients(List<Patient> patients) {
		this.patients = patients;
	}

	

	
	
	

	
}
