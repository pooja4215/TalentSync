package com.user.request;

import lombok.Data;

@Data
public class UserLoginRequest {

	private String userEmail;
	
	private String userPassword;
}
