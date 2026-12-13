package com.hms.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Ambulance {
	
	@Id
	private int id;
	private String  color;
	private int number;
	
	public Ambulance() {
		// TODO Auto-generated constructor stub
	}

	public Ambulance(int id, String color, int number) {
		
		this.id = id;
		this.color = color;
		this.number = number;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}
	


}
