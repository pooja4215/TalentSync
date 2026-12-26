package com.user.entity;

import java.time.LocalDateTime;

import com.user.enums.UserRole;
import com.user.enums.UserStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
@Id
@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Integer userId;

 private String userFullname;
 
 @Column(unique= true, nullable=false)
 private String userEmail;
 
 
 private String userPassword;
 
 private String phone;
 
 @Enumerated(EnumType.STRING)
 private  UserRole role;
 
 @Enumerated(EnumType.STRING)
 private UserStatus status;
 

 private LocalDateTime createAt;
	
@PrePersist
public  void onCreate() {
	this.createAt=LocalDateTime.now();
}
	
}
