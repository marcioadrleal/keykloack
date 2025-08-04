package br.com.curso.spring_keycloak.services;

import org.springframework.http.ResponseEntity;

import br.com.curso.spring_keycloak.model.User;

public interface LoginServices<T> {
	
	ResponseEntity<T> login(User user);
	
	ResponseEntity<T> refreshToken( String tokenRefresh);

}
