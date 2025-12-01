package com.ramanasoft.user.dto;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RequestDto {
	
	 @NotEmpty(message = "Name is required")
	 private String name;
	 @Pattern(regexp = "^[A-Za-z0-9._%+-]+@(gmail\\.com|outlook\\.com|zoho\\.com})$", message = "Invalid email format. Please provide a valid Gmail address.")
	 private  String email;
	 @NotEmpty(message = "Mobile Number is required")
	 @Pattern(regexp = "^[0-9]{10}$", message = "Invalid phone number format.")
	 private String mobileNumber;
	
}