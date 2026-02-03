package com.projectoperations.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Location {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(length = 100)
	private String code;
	
	@Enumerated(EnumType.STRING)
	private LocationType type;

	private Double latitude;
	private Double longitude;

	private String parentCode;

	@Enumerated(EnumType.STRING)
	private LocationType parentType;

	@OneToMany(mappedBy = "location", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
	private List<Translation> translations;

    public Long getId() {
    	return id;
		}
    public void setId(Long id) {
    	this.id = id;
		}
    public String getCode() {
    	return code;
		}
    public void setCode(String code) {
    	this.code = code;
		}
    public LocationType getType() {
    	return type;
		}
    public void setType(LocationType type) {
    	this.type = type;
		}
    public Double getLatitude() {
    	return latitude;
		}
    public void setLatitude(Double latitude) {
    	this.latitude = latitude;
		}
    public Double getLongitude() {
    	return longitude;
		}
    public void setLongitude(Double longitude) {
    	this.longitude = longitude;
		}
    public String getParentCode() {
    	return parentCode;
		}
    public void setParentCode(String parentCode) {
    	this.parentCode = parentCode;
		}
    public LocationType getParentType() {
    	return parentType;
		}
    public void setParentType(LocationType parentType) {
    	this.parentType = parentType;
		}
    public List<Translation> getTranslations() {
    	return translations;
		}
    public void setTranslations(List<Translation> translations) {
    	this.translations = translations;
		}
	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getDescription() {
		// TODO Auto-generated method stub
		return null;
	}
	

		
	}



