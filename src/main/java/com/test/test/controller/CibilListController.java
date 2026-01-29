package com.test.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.test.entity.UserCIBIL;
import com.test.test.service.UserCIBILService;

@RestController
@RequestMapping("cibil")
public class CibilListController {
	
	@Autowired
	UserCIBILService userCIBILService;
	
	@GetMapping("health")
	public ResponseEntity<String> health() {
		return new ResponseEntity<>("User Test Project working Fine", HttpStatus.OK);
	}
	
	@GetMapping("user-data")
	public ResponseEntity<List<UserCIBIL>> getData() {
		
		return new ResponseEntity<>(userCIBILService.getUserCIBILList(), HttpStatus.OK);
	}

	
	@PutMapping("add-user")
	public ResponseEntity<UserCIBIL> addUser(@RequestBody UserCIBIL userCIBIL) {
		System.out.println("Test");
	    UserCIBIL savedUser = userCIBILService.addUserCIBIL(userCIBIL);
	    return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}
}
