package com.otp.controller;
/*
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.otp.entity.RegisterRequest;
import com.otp.entity.RegisterResponse;
import com.otp.entity.User;
import com.otp.service.UserService;



@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest) {
          RegisterResponse res= userService.registerResponse(registerRequest);
          return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
    }
    
    @PostMapping("/verify")
    public ResponseEntity<?> verifyUser(@RequestParam String email,@RequestParam String otp) {
          try {
        	  userService.verify(email, otp);
          return new ResponseEntity<>("User verified successfully!",HttpStatus.OK);
          }catch(Exception e) {
        	  return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
          }
    }
          @PostMapping("/login")
          public ResponseEntity<?> login(@RequestParam String email,@RequestParam String password) {
                try {
              	 User user= userService.login(email, password);
                return new ResponseEntity<>(user,HttpStatus.OK);
                }catch(Exception e) {
              	  return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
                }
    }
}
*/





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.otp.entity.RegisterRequest;
import com.otp.entity.RegisterResponse;
import com.otp.entity.User;
import com.otp.service.UserService;

@Controller
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String register(RegisterRequest registerRequest, Model model) {
        try {
            RegisterResponse res = userService.registerResponse(registerRequest);
            model.addAttribute("message", "Registration successful! Check your email for OTP.");
            return "verify";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/verify")
    public String verifyPage() {
        return "verify";
    }

    @PostMapping("/verify")
    public String verifyUser(@RequestParam String email, @RequestParam String otp, Model model) {
        try {
            userService.verify(email, otp);
            model.addAttribute("message", "User verified successfully!");
            return "login";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "verify";
        }
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model) {
        try {
            User user = userService.login(email, password);
            model.addAttribute("message", "Login successful!");
            // Redirect to a dashboard or home page after successful login
            return "redirect:/api/auth/dashboard";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "login";
        }
    }
    
    @GetMapping("/dashboard")
    public String dashboardPage(Model model) {
        // You can add attributes to the model for the dashboard page here
        return "dashboard";
    }
}

