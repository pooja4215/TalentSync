package com.user.request;

import lombok.Data;

@Data
public class UserRegisterRequest {

	private String userFullname;
	
	private String userEmail;
	
	private String userPassword;
	
	private String phone;
}
