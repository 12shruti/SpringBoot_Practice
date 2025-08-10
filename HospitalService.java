package com.hospitalmanagementsystem.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.hospitalmanagementsystem.ResponseStructure;
import com.hospitalmanagementsystem.Dao.HospitalDao;
import com.hospitalmanagementsystem.Repository.HospitalJpaRepository;
import com.hospitalmanagementsystem.entity.Hospital;


@Service
public class HospitalService {
	
	@Autowired
	HospitalDao dao;  
	
	public String saveHospital(Hospital hospital) {
		 
		return dao.saveHospital(hospital);
	}
	
	public   List<Hospital> getAll(){
		return dao.getAll();
	}
	
	
	public ResponseEntity<ResponseStructure<Hospital>> findUsingId(int id) {
		Optional<Hospital> hos = dao.findUsingId(id);
		if(hos.isPresent()) {
			ResponseStructure<Hospital> response=new ResponseStructure();
			response.setDate(LocalDate.now());
			response.setStatus("Success");
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setObj(hos.get());
			return new ResponseEntity<ResponseStructure<Hospital>>(response,HttpStatus.FOUND);
		}
		else {
			ResponseStructure<Hospital> response=new ResponseStructure();
			response.setDate(LocalDate.now());
			response.setStatus("Failure");
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			return new ResponseEntity<ResponseStructure<Hospital>>(response,HttpStatus.NOT_FOUND);
			
		}
	}
	
	public String deleteId(int id) {
		return dao.deleteId(id);
	}
	
	

}
