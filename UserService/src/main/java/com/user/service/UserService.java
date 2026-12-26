package com.user.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.user.dto.UserDto;
import com.user.request.UserLoginRequest;
import com.user.request.UserRegisterRequest;
import com.user.request.UserUpdateRequest;

@Service
public interface UserService {

	public UserDto register(UserRegisterRequest request);
	
	public UserDto login(UserLoginRequest request);
	
	public UserDto getById(Integer userId);
	
	public List<UserDto> getAllUser();
	
	public UserDto update(Integer userId, UserUpdateRequest request);
	
	public void deleteUserById(Integer userId);
	
}
