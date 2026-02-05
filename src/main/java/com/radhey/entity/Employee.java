package com.radhey.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
// for create table in the database with table name bydefault use class name
@Entity(name="emplo")
public class Employee {
//	for primary key
	@Id
//	for id value auto increment
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
//	for change column name
	@Column(name="emp_name")
	private String name;
	private String gender;
	private int salary;
	
//	No reflect in the database
	@Transient
	private String country;
	
	public Employee() {
		super();
	}
	public Employee( String name, String gender, int salary, String country) {
		super();
		this.name  = name;
		this.gender = gender;
		this.salary = salary;
		this.country = country;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getGender() {
		return gender;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public int getSalary() {
		return salary;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getCountry() {
		return country;
	}
	
	public String toString() {
		return "Employee[id= "+id+", name= "+name+", gender= "+gender+",salary= "+salary+" ,country= "+country+"]";
	}

}
