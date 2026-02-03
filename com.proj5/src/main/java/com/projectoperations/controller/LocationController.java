package com.projectoperations.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projectoperations.dto.LocationResponse;
import com.projectoperations.entity.Location;
import com.projectoperations.entity.LocationType;
import com.projectoperations.service.LocationService;

@RestController
@RequestMapping("/travel/locations")
public class LocationController {
	private final LocationService service;
	public LocationController(LocationService service) {
		this.service = service;
	    }

	    // GET ALL
	    @GetMapping
	    public List<LocationResponse> getAll(
	            @RequestHeader(value = "Accept-Language", required = false) String lang) {
	        return service.getAllLocations(lang);
	    }

	    // GET BY TYPE + CODE
	    @GetMapping("/{type}/{code}")
	    public LocationResponse getOne(
	            @PathVariable LocationType type,
	            @PathVariable String code,
	            @RequestHeader(value = "Accept-Language", required = false) String lang) {
	        return service.getLocation(type, code, lang);
	    }

	    // CREATE
	    @PostMapping("/{type}/{code}")
	    public Location create(@PathVariable LocationType type,
                               @PathVariable String code,
	    		               @RequestBody Location location) {
	    	location.setType(type);
	        location.setCode(code);
	        return service.save(location);
	    }

	    
	}



