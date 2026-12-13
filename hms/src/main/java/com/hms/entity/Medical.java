package com.hms.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Medical {
	
	@Id
	private int id;
	private String name;
	private String type;
	
	public Medical() {
		// TODO Auto-generated constructor stub
	}

	public Medical(int id, String name, String type) {
		super();
		this.id = id;
		this.name = name;
		this.type = type;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	
	
	

}
