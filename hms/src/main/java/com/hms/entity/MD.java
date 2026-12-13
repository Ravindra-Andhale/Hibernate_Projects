package com.hms.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class MD {

	@Id
	private int id;
	private String name;
	private int age;
	private int exp;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Address> address;
	
	public MD() {
		// TODO Auto-generated constructor stub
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getExp() {
		return exp;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

	public List<Address> getAddress() {
		return address;
	}

	public void setAddress(List<Address> address) {
		this.address = address;
	}

	public MD(int id, String name, int age, int exp, List<Address> address) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.exp = exp;
		this.address = address;
	}

		
}
