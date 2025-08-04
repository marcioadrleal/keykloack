package br.com.curso.spring_keycloak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.curso.spring_keycloak.model.User;
import br.com.curso.spring_keycloak.services.LoginServices;
import jakarta.validation.Valid;

@RestController
public class AuthController {
	
	
	@Autowired
	private LoginServices<String> loginServices;
	
	@PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody User user) {
      return loginServices.login(user);
	}


	@PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestParam("refresh_token") String token) {
      return loginServices.refreshToken(token);
	}
	
}
