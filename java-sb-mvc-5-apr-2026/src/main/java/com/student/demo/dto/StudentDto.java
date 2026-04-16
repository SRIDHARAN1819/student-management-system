package com.student.demo.dto;

public class StudentDto {
	Integer roll;
	String name;
	String email;
	String password;
	public StudentDto() {}

	public StudentDto(Integer roll, String name, String email, String password) {
	super();
	this.roll = roll;
	this.name = name;
	this.email = email;
	this.password = password;
	}
	public Integer getRoll() {
	return roll;
	}
	public void setRoll(Integer roll) {
	this.roll = roll;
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
	public String getPassword() {
	return password;
	}
	public void setPassword(String password) {
	this.password = password;
	}

}
