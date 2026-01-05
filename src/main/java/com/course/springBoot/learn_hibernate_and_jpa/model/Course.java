package com.course.springBoot.learn_hibernate_and_jpa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public 	class Course {
	@Id
	private long id;
	private String name;
	private String author;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	
}
