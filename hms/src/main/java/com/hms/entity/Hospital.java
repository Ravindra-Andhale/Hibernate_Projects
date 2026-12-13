package com.hms.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Hospital {
	
	@Id
	private int id;
	private String name;
	private String location;
	
	@OneToOne(cascade = CascadeType.ALL)
	private MD md;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Drivers> drivers;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Doctor> doctor;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Medical medical ;
	
	
	public Hospital() {
	}


	public Hospital(int id, String name, String location, MD md, List<Drivers> drivers, List<Doctor> doctor,
			Medical medical) {
		this.id = id;
		this.name = name;
		this.location = location;
		this.md = md;
		this.drivers = drivers;
		this.doctor = doctor;
		this.medical = medical;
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


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public MD getMd() {
		return md;
	}


	public void setMd(MD md) {
		this.md = md;
	}


	public List<Drivers> getDrivers() {
		return drivers;
	}


	public void setDrivers(List<Drivers> drivers) {
		this.drivers = drivers;
	}


	public List<Doctor> getDoctor() {
		return doctor;
	}


	public void setDoctor(List<Doctor> doctor) {
		this.doctor = doctor;
	}


	public Medical getMedical() {
		return medical;
	}


	public void setMedical(Medical medical) {
		this.medical = medical;
	}
	
	
	
	
	
	
}
