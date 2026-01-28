//package com.test.test.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.test.test.service.UserCIBILService;
//
//@RestController
//@RequestMapping("user")
//public class UserDataController {
//	
//	@Autowired
//	UserCIBILService userCIBILService;
//	
//	@Value("${app.name}")
//    private String appName;
//	
//	@GetMapping("health")
//	public ResponseEntity<String> health() {
//		return new ResponseEntity<>("User Test Project working Fine", HttpStatus.OK);
//	}
//	
//
//	@GetMapping("value")
//	public ResponseEntity<String> value() {
//		return new ResponseEntity<>("Properties value is "+ appName, HttpStatus.OK);
//	}
//	
//
//}
