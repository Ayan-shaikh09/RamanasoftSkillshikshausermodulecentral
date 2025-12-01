package com.ramanasoft.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ramanasoft.user.dto.RequestDto;
import com.ramanasoft.user.dto.ResponseDto;
import com.ramanasoft.user.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
		private final UserService service;
		public UserController(UserService service) {
			this.service=service;
		}
		@PostMapping("/register")
		public ResponseEntity<RequestDto> registerUser(@RequestBody RequestDto dto){
		RequestDto requestDto=service.registerUser(dto);
		return new ResponseEntity<>(requestDto, HttpStatus.CREATED);
		}
		
		@PostMapping("/send-otp")
		public ResponseEntity<String>sendOtp(@RequestParam String identifier){
			String otp=service.sendOtp(identifier);
			return new ResponseEntity<>(otp,HttpStatus.OK);
		}
		
		@PostMapping("/verify-otp")
		public ResponseEntity<String> verifyOtp(@RequestParam String identifier, @RequestParam String otp){
			String verify=service.verifyOtp(identifier, otp);
			return new ResponseEntity<>(verify,HttpStatus.OK);
			
		}
		@PostMapping("/login")
		public ResponseEntity<ResponseDto>loginByOtp(@RequestParam String identifier,@RequestParam String otp){
			ResponseDto login=service.loginByOtp(identifier, otp);
			return new ResponseEntity<>(login,HttpStatus.OK);
		}
		@PutMapping("/update")
		public ResponseEntity<ResponseDto>updateProfile(@RequestParam String identifier, @RequestBody RequestDto dto){
			ResponseDto update=service.updateProfile(identifier, dto);
			return new ResponseEntity<>(update,HttpStatus.OK);
		
		}
}
