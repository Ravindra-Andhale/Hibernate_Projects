package com.hms.driver;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.hms.entity.Address;
import com.hms.entity.Ambulance;
import com.hms.entity.Doctor;
import com.hms.entity.Drivers;
import com.hms.entity.Hospital;
import com.hms.entity.MD;
import com.hms.entity.Medical;
import com.hms.entity.Patient;


public class HmsDriver {
	public static void main(String[] args) {
		
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("ravi");
		EntityManager em= emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		
		Address a1= new Address(102,"Temprory", 443022);
		Address a2= new Address(103,"Temprory", 332200);
		Address a3= new Address(101,"Temprory", 123456);
		
		List<Address> addresses= Arrays.asList(a1,a2,a3);
		
		MD md= new MD(201, "Sachin",70, 49, addresses);
		
		Ambulance ambulance1= new Ambulance(301, "white", 3442);
		Drivers driver1= new Drivers(401, "salman", 7654,2486542946l, ambulance1);
		
		Ambulance ambulance2= new Ambulance(302, "white", 3342);
		Drivers driver2= new Drivers(402, "sohel", 7664,9886542946l, ambulance2);
		
		List<Drivers> driver=Arrays.asList(driver1,driver2 );
		
		Patient patient1= new Patient(501, "samir", "Acne", 23);
		Patient patient2= new Patient(502, "shiv", "Allergies", 23);
		Patient patient3= new Patient(503, "tanu", "Face Acne", 23);
		Patient patient4= new Patient(504, "anu", "Back Problem", 23);
		
		List<Patient> patients1= Arrays.asList(patient1,patient4);
		List<Patient> patients2= Arrays.asList(patient3,patient2);
		
		Doctor doctor1= new Doctor(601, "Sham", "General",50000,patients1);
		Doctor doctor2= new Doctor(602, "Ram", "General",55000,patients2);
		List<Doctor> doctors= Arrays.asList(doctor1,doctor2);
		
		Medical medical= new Medical(701, "Radha","Private" );
		
		Hospital h= new Hospital(801, "Sancheti", "Shivaji Nagar", md, driver, doctors, medical);	
		
		et.begin();
		em.persist(h);
		et.commit();
		
	}

}
