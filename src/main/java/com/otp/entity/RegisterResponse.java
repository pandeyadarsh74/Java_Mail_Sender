package com.otp.entity;

public class RegisterResponse {

	 private String username;
	    private String email;
		
	    
		public String getUserName() {
			return username;
		}
		public void setUserName(String userName) {
			this.username = userName;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public RegisterResponse() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
}
