package com.microservices1.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.microservices1.filter.JwtFilter;

import jakarta.servlet.Filter;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {
	
	
	@Bean
    public PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }
			
	
			String[] publicEndpoints = {
			        
			        "/v3/api-docs/**",
			        "/swagger-ui/**",
			        "/swagger-ui.html",
			        "/swagger-resources/**",
			        "/webjars/**",
			        "/actuator/**", 
			        "/eureka/**"
			    };
	
			
		@Autowired
		private JwtFilter filter;
		
	 @Bean
		public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception{
			
			http.authorizeHttpRequests( req -> {
				req.requestMatchers(publicEndpoints)
				   .permitAll()
//				   .requestMatchers("/api/v1/admin/welcome").hasRole("ADMIN") 
				   .anyRequest()
				   .authenticated();			
			})
			.addFilterBefore(filter , UsernamePasswordAuthenticationFilter.class);
			
			return http.csrf().disable().build();
		}
	
	 
	 
}

