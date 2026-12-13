package com.hms.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Patient {
	@Id
	private int id;
	private String name;
	private String diesease;
	private int age;
	
	public Patient() {
		// TODO Auto-generated constructor stub
	}

	public Patient(int id, String name, String diesease, int age) {
		
		this.id = id;
		this.name = name;
		this.diesease = diesease;
		this.age = age;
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

	public String getDiesease() {
		return diesease;
	}

	public void setDiesease(String diesease) {
		this.diesease = diesease;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	

	


}
