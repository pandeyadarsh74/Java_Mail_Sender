package com.otp.service;

import com.otp.entity.RegisterRequest;
import com.otp.entity.RegisterResponse;
import com.otp.entity.User;

public interface UserService {

	 RegisterResponse registerResponse(RegisterRequest registerRequest);
	 void verify(String email,String otp);
	 User login(String email,String password);
	}
