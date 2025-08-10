package com.lms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.entity.PublicHoliday;
import com.lms.exceptions.PublicHolidayNotFoundException;
import com.lms.service.PublicHolidayService;

@RestController
@RequestMapping("/api/public-holidays")
//@CrossOrigin(origins = "http://localhost:3000")
public class PublicHolidayController {
  
	@Autowired
	private PublicHolidayService publicHolidayService;
	
	@GetMapping
	public ResponseEntity<List<PublicHoliday>> getAllHolidays(){
		List<PublicHoliday> holidays = publicHolidayService.getAllHolidays();
		return ResponseEntity.ok(holidays);
	}
	
	
	
	@PostMapping("/add")
	public ResponseEntity<PublicHoliday> addHoliday(@RequestBody PublicHoliday publicHoliday){
		PublicHoliday saved = publicHolidayService.addHoliday(publicHoliday);
		return ResponseEntity.ok(saved);
	}
//	@DeleteMapping("/{id}")
//	public ResponseEntity<String> deleteHoliday(@PathVariable Long id) throws PublicHolidayNotFoundException {
//		publicHolidayService.deleteHoliday(id);
//		return ResponseEntity.ok("Holiday deleted with id : "+id);
//	}
}
