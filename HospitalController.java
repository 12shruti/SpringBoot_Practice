package com.hospitalmanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalmanagementsystem.ResponseStructure;
import com.hospitalmanagementsystem.Dao.HospitalDao;
import com.hospitalmanagementsystem.Repository.HospitalJpaRepository;
import com.hospitalmanagementsystem.entity.Hospital;
import com.hospitalmanagementsystem.service.HospitalService;

@RestController
public class HospitalController {
	 
	 
	@Autowired
	HospitalService hs;
	
	
	@PostMapping("/save")
	public String saveHospital(@RequestBody Hospital hospital) {
		 
		return hs.saveHospital(hospital);
	}
	
	
	@GetMapping("/findAll")
	public   List<Hospital> getAll(){
		return hs.getAll();
	}
	
	
	@GetMapping("/findById")
	public ResponseEntity<ResponseStructure<Hospital>> findUsingId(@RequestParam int id) {
		 return hs.findUsingId(id);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteId(@PathVariable int id) {
		 
		return hs.deleteId(id) ;
	}

}
