package com.student.demo.dto;

public class ResourceNotFound {
	String err;

	public String getErr() {
	return err;
	}

	public void setErr(String err) {
	this.err = err;
	}

	public ResourceNotFound(String err) {
	super();
	this.err = err;
	}

}
