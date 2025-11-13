package com.test.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="Tenant")
public class Tenant 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="tenant_id")
	private Long id;
	
	private String name;
	private String city;
	private String email;
	private int age;
	
	@ManyToOne
	@JoinColumn(name = "pg_place_id")
	@JsonBackReference
	private PgPlace pgPlace;

	
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}	
	public PgPlace getPgPlace() {
		return pgPlace;
	}
	public void setPgPlace(PgPlace pgPlace) {
		this.pgPlace = pgPlace;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	

}
