package com.projectoperations.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.projectoperations.dto.LocationResponse;
import com.projectoperations.entity.Location;
import com.projectoperations.entity.LocationType;
import com.projectoperations.entity.Translation;
import com.projectoperations.repository.LocationRepository;
import com.projectoperations.repository.TranslationRepository;

@Service
public class LocationService {
	 private final LocationRepository locationRepo;
	 private final TranslationRepository translationRepo;
	 public LocationService(LocationRepository locationRepo,
			 TranslationRepository translationRepo) {
		 this.locationRepo = locationRepo;
	     this.translationRepo = translationRepo;
	    }

	    // 🔹 GET ALL LOCATIONS
	 public List<LocationResponse> getAllLocations(String language) {
		 return locationRepo.findAll().stream()
				 .map(loc -> mapToResponse(loc, language))
	             .collect(Collectors.toList());
	    }

	    // 🔹 GET LOCATION BY TYPE + CODE
	 public LocationResponse getLocation(LocationType type, String code, String language) {
		 Location location = locationRepo.findByTypeAndCode(type, code)
				 .orElseThrow(() -> new RuntimeException("Location not found"));
		 return mapToResponse(location, language);
	    }

	    // 🔹 CREATE
	 public Location save(Location location) {
		 return locationRepo.save(location);
	    }


	    // 🔹 MAPPING LOGIC (Location + Translation)
	 private LocationResponse mapToResponse(Location loc, String language) {
		 Translation translation = translationRepo
				 .findByLocation_CodeAndLanguage(loc.getCode(),
						 language != null ? language : "en")
				 .orElse(null);
		 

	        LocationResponse res = new LocationResponse();
	        res.code = loc.getCode();
	        res.type = loc.getType();
	        res.latitude = loc.getLatitude();
	        res.longitude = loc.getLongitude();
	        res.parentCode = loc.getParentCode();
	        res.parentType = loc.getParentType();

	        if (translation != null) {
	            res.name = translation.getName();
	            res.description = translation.getDescription();
	        }

	        return res;
	    }
	}


