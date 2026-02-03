package com.projectoperations.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Translation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;   
	private String language;
	private String name;
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "location_code", nullable = false)
	private Location location;
	
	public Long getId() {
		return id;
		}
	public void setId(Long id) {
		this.id = id;
		}
	public String getLanguage() {
		return language;
		}
	public void setLanguage(String language) {
		this.language = language;
		}
	public String getName() {
		return name;
		}
	public void setName(String name) {
		this.name = name;
		}
	public String getDescription() {
		return description;
		}
	public void setDescription(String description) {
		this.description = description;
		}
	public Location getLocation() {
		return location;
		}
	public void setLocation(Location location) {
		this.location = location;
		}

	    
	}



