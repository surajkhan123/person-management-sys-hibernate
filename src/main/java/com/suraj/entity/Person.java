package com.suraj.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="person")
public class Person {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String email;
	private String phono;
	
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhono() {
		return phono;
	}
	public void setPhono(String phono) {
		this.phono = phono;
	}
	
}

/*
 * Create a maven webapp project (servlet project).
 * Add servlet, hibernate and postgre dependencies.
 * do build path configuration
 * and add persistence file
 * 
 * Create entity class called Person and have datamembers
 * for Person as personid, personname, phono, email
 * make the datamembers as private and generate getter and setter methods.
 * 
 * Create a html page form which can accept Person info like
 * person name, phono, email
 * 
 * Create a servlet class which will read all data from html page
 * and store it in variable. Using hibernate store all data
 * into database by creating object of Person and set the respective values.
 * 
 * When you click on submit of html page, this servlet class has to be triggered and 
 * data must be stored in database.
 * [here no main method is used, everything written in doGet() method.]
 *  -------------------------------------------------------
 *  read id,email,phono from form and update one person
 *  
 *  read id from form and delete data 
 *  read email from form and display data 
 *  read phono from form and display data
 */

