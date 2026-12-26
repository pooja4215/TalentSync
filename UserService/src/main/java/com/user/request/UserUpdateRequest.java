package com.user.request;

import lombok.Data;

@Data
public class UserUpdateRequest {

	private  String userFullname;
	
	private String userEmail;
	
	private String userPassword;
	
	private String phone;
	
	
}
