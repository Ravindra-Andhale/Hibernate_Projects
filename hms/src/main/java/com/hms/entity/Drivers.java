package com.hms.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Drivers {
	@Id
	private int id;
	private String  name;
	private int license;
	private long contNO;
	
	@OneToOne( cascade = CascadeType.ALL)
	private Ambulance ambulance;
	
	public Drivers() {
		// TODO Auto-generated constructor stub
	}

	public Drivers(int id, String  name, int license, long contNO, Ambulance ambulance) {
		super();
		this.id = id;
		this.name = name;
		this.license = license;
		this.contNO = contNO;
		this.ambulance = ambulance;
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

	public void setName(String  name) {
		this.name = name;
	}

	public int getLicense() {
		return license;
	}

	public void setLicense(int license) {
		this.license = license;
	}

	public long getContNO() {
		return contNO;
	}

	public void setContNO(int contNO) {
		this.contNO = contNO;
	}

	public Ambulance getAmbulance() {
		return ambulance;
	}

	public void setAmbulance(Ambulance ambulance) {
		this.ambulance = ambulance;
	}
	
	



}
