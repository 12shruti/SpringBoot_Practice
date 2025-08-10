package com.hospitalmanagementsystem.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.hospitalmanagementsystem.ResponseStructure;
import com.hospitalmanagementsystem.Repository.HospitalJpaRepository;
import com.hospitalmanagementsystem.entity.Hospital;
import com.hospitalmanagementsystem.service.HospitalService;

@Repository
public class HospitalDao {
	
	 
	
	@Autowired
	HospitalJpaRepository hjpa;
	
	public Optional<Hospital> findUsingId(int id) {
		 return hjpa.findById(id);
	}
	
	public String saveHospital(Hospital hospital) {
		hjpa.save(hospital);
		return hospital.getName();
	}
	
	public   List<Hospital> getAll(){
		return hjpa.findAll();
	}
	
	public String deleteId(int id) {
		Optional<Hospital> hos = hjpa.findById(id);
		if(hos.isPresent()) {
			hjpa.deleteById(id);
			return "Deleted Successfully";
		}
		else {
			return "ID Doesn't exixst";
		}
		
		
	}

}
