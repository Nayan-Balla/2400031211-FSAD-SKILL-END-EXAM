package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Hotel {
	
	public int gethotelid() {
		return hotelid;
	}
	public void sethotelid(int hotelid) {
		hotelid = hotelid;
	}
	public String getname() {
		return name;
	}
	public void setName(String name) {
		name = name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	@Id
	private int hotelid;
	private String name;
	private String status;
	private LocalDate date;
}
