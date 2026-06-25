package com.abc.demo.DoctorApp.CONTROLLER;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.SERVICE.DoctorService;

@RestController
@RequestMapping("/doctors")
@CrossOrigin(origins="http://localhost:5173/")
public class DoctorController {
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping("/create")
	public String recieveData(@RequestBody DoctorEntity doctorDetails)
	{
		return doctorService.createDoctor(doctorDetails);
	}
	
	@GetMapping("/all")
	public List<DoctorEntity> getAllDoctors() {
		return doctorService.readAllDoctors();
	}
	
	// MODIFIED: Added this missing mapping to call your readParticularDoctor service method
	@GetMapping("/{id}")
	public ArrayList<Object> getParticularDoctor(@PathVariable int id) {
		return doctorService.readParticularDoctor(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteDoctor(@PathVariable int id) {
		doctorService.deleteDoctor(id);
		return "Doctor deleted successfully!";
	}
}