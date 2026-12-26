package com.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.UserDto;
import com.user.request.UserLoginRequest;
import com.user.request.UserRegisterRequest;
import com.user.response.ApiResponse;
import com.user.service.UserService;



@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService uservice;
	
	@PostMapping("/create")
	public ResponseEntity<?> register(@RequestBody UserRegisterRequest request){
		UserDto dto=uservice.register(request);
		ApiResponse response = new ApiResponse<>("Registration Sucess",dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLoginRequest request){
		UserDto dto=uservice.login(request);
		ApiResponse response = new ApiResponse<>("Login sucess", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
}
