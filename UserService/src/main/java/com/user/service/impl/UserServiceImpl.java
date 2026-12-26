package com.user.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.user.dto.UserDto;
import com.user.entity.User;
import com.user.exception.AppException;
import com.user.repository.UserRepository;
import com.user.request.UserLoginRequest;
import com.user.request.UserRegisterRequest;
import com.user.request.UserUpdateRequest;
import com.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private UserRepository urepo;
	
	@Transactional
	@Override
	public UserDto register(UserRegisterRequest request) {
		User existing= urepo.findByUserEmail(request.getUserEmail()).orElse(null);
		if(existing !=null) {
			throw new AppException("EmailId is already exist!",HttpStatus.CONFLICT);
		}
		User user=mapper.map(request, User.class);
		user= urepo.save(user);
		UserDto dto=mapper.map(user, UserDto.class);
		return dto;
	}

	@Override
	public UserDto login(UserLoginRequest request) {
		User existing=urepo.findByUserEmail(request.getUserEmail()).orElse(null);
		if(existing==null) {
			throw new AppException("Invalid email id", HttpStatus.BAD_REQUEST);
		}
		if(!existing.getUserPassword().equals(request.getUserPassword())) {
			throw new AppException("Invalid Password", HttpStatus.BAD_REQUEST);
		}
		return null;
	}

	@Override
	public UserDto getById(Integer userId) {
		
		return null;
	}

	@Override
	public List<UserDto> getAllUser() {
	
		return null;
	}

	@Override
	public UserDto update(Integer userId, UserUpdateRequest request) {
		
		return null;
	}

	@Override
	public void deleteUserById(Integer userId) {
		
		
	}

}
