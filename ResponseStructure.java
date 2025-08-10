package com.hospitalmanagementsystem;

import java.time.LocalDate;

public class ResponseStructure<T> {
	
	private String status;
	private int statusCode;
	private LocalDate date;
	private T obj;
	public String getStatus() {
		return status;
	}
	public int getStatusCode() {
		return statusCode;
	}
	public LocalDate getDate() {
		return date;
	}
	public T getObj() {
		return obj;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public void setObj(T obj) {
		this.obj = obj;
	}
	

}
