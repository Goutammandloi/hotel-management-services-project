package com.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.dto.ApiResponse;
import com.authservice.dto.LoginDto;
import com.authservice.dto.UserDto;
import com.authservice.entity.UserEntity;
import com.authservice.repository.UserRepository;
import com.authservice.service.AuthService;
import com.authservice.service.JwtService;

@RestController
@RequestMapping("/api/v1/auth/")
public class AuthController {

	@Autowired
    private final UserRepository userRepository;

// registration  
	@Autowired
	private AuthService authService;

    AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
		
	 @PostMapping("/register")
	    public ResponseEntity<ApiResponse<String>> register(@RequestBody UserDto dto) {
		    
	        ApiResponse<String> response = authService.register(dto);
	        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
	    }
	 
//login and authentication 
	 
		@Autowired
		private AuthenticationManager authManager;
		
		 @Autowired
		 private JwtService jwtService;
	 
	 @PostMapping("/login")
	 public  ResponseEntity<ApiResponse<String>> loginCheck(@RequestBody LoginDto loginDto )
	 {
		 ApiResponse<String> response = new ApiResponse<>();
		 	
		 UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginDto.getUsername(),loginDto.getPassword());
		 
		 try {
			 Authentication authenticate = authManager.authenticate(token); 
			 
			 if(authenticate.isAuthenticated()) {
				 
//adding logic for java-jwt token generation
// add this 
//	{			 @Autowired
//				 private JwtService jwtService;
			
				 String jwtToken = jwtService.generateToker(
						 loginDto.getUsername(),
						 authenticate.getAuthorities().iterator().next().getAuthority()
						 
						 );
// }				 
				 response.setMessage("Login sucessful");
				 response.setStatus(200);
				 response.setData(jwtToken);
				 return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));
			 	}
			 }			 			 
		catch (Exception e) {
				 e.printStackTrace();			
				 
				 }
		 response.setMessage("login failed");
		 response.setStatus(401);
		 response.setData("Un- Authorized Access ");
		 return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));
		 }
	 
	 
	 @GetMapping("/get-user")
	public UserEntity getUser(@RequestParam String username ) {
		 return userRepository.findByUsername(username);
	 }
 }

