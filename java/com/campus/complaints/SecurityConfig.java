package com.campus.complaints;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

@Configuration
public class SecurityConfig {

	@Bean
	public FilterRegistrationBean<JwtFilter> jwtFilter() {

	    FilterRegistrationBean<JwtFilter> registration = new FilterRegistrationBean<>();

	    registration.setFilter(new JwtFilter()); // 👈 MANUAL OBJECT

	    registration.addUrlPatterns("/*");
	    registration.setOrder(1);

	    return registration;
	}
}