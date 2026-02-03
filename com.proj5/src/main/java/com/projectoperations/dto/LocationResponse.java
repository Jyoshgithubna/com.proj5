package com.projectoperations.dto;


import com.projectoperations.entity.LocationType;

public class LocationResponse {
    public Long id; 
	public String code;
	public String name;
	public LocationType type;
	public Double latitude;
	public Double longitude;
	public String description;
	public String parentCode;
	public LocationType parentType;
	
	

}
