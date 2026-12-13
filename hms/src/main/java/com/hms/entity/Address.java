package com.hms.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Address {
	
	@Id
	private int id;
	private String type ;
	private int picodes;
	
	public Address() {
		// TODO Auto-generated constructor stub
	}

	public Address(int id, String type, int picodes) {
		super();
		this.id = id;
		this.type = type;
		this.picodes = picodes;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getPicodes() {
		return picodes;
	}

	public void setPicodes(int picodes) {
		this.picodes = picodes;
	}
	
	

	

}
