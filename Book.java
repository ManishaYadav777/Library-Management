package com.example.demo.Entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="book")
public class Book 
{

	@Id
	@GeneratedValue (strategy = GenerationType.AUTO)
	private int id;
 
	@Column(name="name")
	private String name;
 
	@Column(name="author")
	private String author;
 
	@Column(name="quantity")
	private int quantity;
 
	private Date addedAt;
 
	private Date updatedAt;
	
	@Transient
	private String message;
	
	@Transient
	private String statuscode;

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

public String getAuthor() {
	return author;
}

public void setAuthor(String author) {
	this.author = author;
}

public int getQuantity() {
	return quantity;
}

public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public Date getAddedAt() {
	return addedAt;
}

public void setAddedAt(Date addedAt) {
	this.addedAt = addedAt;
}

public Date getUpdatedAt() {
	return updatedAt;
}

public void setUpdatedAt(Date updatedAt) {
	this.updatedAt = updatedAt;
}
	
public String getMessage() {
	return message;
}

public void setMessage(String message) {
	this.message = message;
}

public String getStatuscode() {
	return statuscode;
}

public void setStatuscode(String statuscode) {
	this.statuscode = statuscode;
}

}
