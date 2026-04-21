package com.ait.transportesisel.security;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ait.transportesisel.controller.OrderController;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	private static final Logger log = LogManager.getLogger(SecurityConfig.class);

	private final JwtFilter jwtFilter;

	public SecurityConfig(JwtFilter jwtFilter) {
		this.jwtFilter = jwtFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		try {
			http.csrf().disable().authorizeHttpRequests().requestMatchers("/auth/**").permitAll()
					.requestMatchers("/drivers/**", "/orders/**").authenticated().anyRequest().authenticated().and()
					.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		} catch (Exception e) {
			log.error("Error en SecurityConfig.securityFilterChain(): \n" + e.getMessage(), e);
		}
		return http.build();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}
}
