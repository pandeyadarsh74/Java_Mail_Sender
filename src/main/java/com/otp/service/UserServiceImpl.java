package com.otp.service;

import java.util.Random;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otp.entity.RegisterRequest;
import com.otp.entity.RegisterResponse;
import com.otp.entity.User;
import com.otp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private EmailService emailService;

	public UserServiceImpl(UserRepository userRepo) {
		super();
		this.userRepo = userRepo;
	}

	@Override
	public RegisterResponse registerResponse(RegisterRequest registerRequest) {
		User existingUser=userRepo.findByEmail(registerRequest.getEmail());
		if(existingUser!=null && existingUser.isVerified()) {
			throw new RuntimeException("User Already Registered");
			}
		User user = new User();
		user.setUsername(registerRequest.getUsername());
		user.setEmail(registerRequest.getEmail());
		user.setPassword(registerRequest.getPassword());
		String otp= generateOTP();
		user.setOtp(otp);
		User user1=userRepo.save(user);
		sendVerificationEmail(user1.getEmail(), otp);
		
		RegisterResponse registerResponse=new RegisterResponse();
		registerResponse.setEmail(user1.getEmail());
		registerResponse.setUserName(user1.getUsername());
		return registerResponse;
	}
	
	private String generateOTP() {
		Random random = new Random();
		int otpVal=100000+random.nextInt(900000);
		return String.valueOf(otpVal);
	}
	private void sendVerificationEmail(String email,String otp) {
		String subject = "Email verification";
		String body ="Your verification otp: "+otp;
		emailService.sendEmail(email, subject, body);
		
	}

	@Override
	public void verify(String email, String otp) {
		User user1 = userRepo.findByEmail(email);
		if(user1 == null) {
			throw new RuntimeException("User not found!");
		}else if(user1.isVerified()) {
			throw new RuntimeException("User already verified!");
			}else if(otp.equals(user1.getOtp())) {
				user1.setVerified(true);
				userRepo.save(user1);
			}else {
				throw new RuntimeException("Internal server error!");
			}
		
	}

	@Override
	public User login(String email, String password) {
		User u = userRepo.findByEmail(email);
		if(u!=null && u.isVerified() &&u.getPassword().equals(password)) {
			return u;
			}else {
				throw new RuntimeException("Internal server error!");
			}
		
	}

}
