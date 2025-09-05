package com.example.HMS_Demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.HMS_Demo.entity.HMS;
import com.example.HMS_Demo.service.HMS_Service;

@RestController
@RequestMapping("/api/Invoice")
public class HMS_Controller {
	private final HMS_Service hms_Service ;
	public HMS_Controller(HMS_Service hms_Service) {
		this.hms_Service=hms_Service;
	}
@PostMapping
public HMS createHms(@RequestBody HMS hms) {
	return hms_Service.saveHms(hms);
}
@GetMapping("/{id}")
public HMS getHmsById(@PathVariable long id) {
	return hms_Service.getHmsById(id);
}
@PutMapping("/{id})")
public HMS updateHms(@PathVariable long id,@RequestBody HMS hms) {
	return hms_Service.updateHms(id, hms);
}
@DeleteMapping("/{id}")
public void deleteHms(@PathVariable Long id) {
	hms_Service.deleteHms(id);
	}
}
