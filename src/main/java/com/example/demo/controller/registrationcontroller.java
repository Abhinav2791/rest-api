package com.example.demo.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.services.registrationservices;


@RestController
@RequestMapping("/api/v1")
public class registrationcontroller {

	@Autowired
	registrationservices service;
	
	@PostMapping("/add")
	public String adduser(@RequestBody registration r) {
		return service.adduser(r);
	}
	@GetMapping("/getall")
	public List<registration> getall() {
		return service.getall();
	}
	@GetMapping("/getbyemail/{email}")
	public Optional<registration> getbyemail(@PathVariable String email){
		return service.getbyemail(email);
	}
	@DeleteMapping("/deletebyemail/{email}")
	public String deleteuser(@PathVariable String email) {
		return service.deleteuser(email);
	}
	}
	
	
	
