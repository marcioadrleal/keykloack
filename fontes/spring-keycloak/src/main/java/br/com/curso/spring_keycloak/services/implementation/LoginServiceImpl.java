package br.com.curso.spring_keycloak.services.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;

import br.com.curso.spring_keycloak.components.HttpComponent;
import br.com.curso.spring_keycloak.model.User;
import br.com.curso.spring_keycloak.services.LoginServices;
import br.com.curso.spring_keycloak.utils.HttpParamsMapBuilder;

@Service
public class LoginServiceImpl implements LoginServices<String>{

	@Value("${keycloak.auth-server-url}")
	private String KeycloakServerUrl;
	
	@Value("${keycloak.realm}")
	private String realm;
	
	@Value("${keycloak.resource}")
	private String clientId;
	
	@Value("${keycloak.credentials.secret}")
	private String clientSecret;
	
	@Value("${keycloak.user-login.grant-type}")
	private String grantType;
	
	@Autowired
	private HttpComponent httpComponent;
	
	
	@Override
	public ResponseEntity<String> login(User user) {
		httpComponent.httpHeaders().setContentType(MediaType.APPLICATION_FORM_URLENCODED);
	      MultiValueMap<String,String> map = 
	    		  HttpParamsMapBuilder.builder()
	    		  .withClient(clientId)
	    		  .withClientSecret(clientSecret)
	    		  .withGrantType(grantType)
	    		  .withUserName(user.getUsername())
	    		  .withPassword(user.getPassword()).build();
	      HttpEntity<MultiValueMap<String,String>> request = new HttpEntity<>(map,httpComponent.httpHeaders());
	      ResponseEntity<String> response = httpComponent.restTemplate().postForEntity(
	    		  KeycloakServerUrl + "/protocol/openid-connect/token", 
	    		  request, String.class);
	      return ResponseEntity.ok(response.getBody());
	}


	@Override
	public ResponseEntity<String> refreshToken(String tokenRefresh) {
		httpComponent.httpHeaders().setContentType(MediaType.APPLICATION_FORM_URLENCODED);
	      MultiValueMap<String,String> map = 
	    		  HttpParamsMapBuilder.builder()
	    		  .withClient(clientId)
	    		  .withClientSecret(clientSecret)
	    		  .withGrantType("refresh_token")
	    		  .withRefreshToken(tokenRefresh).build();
	      HttpEntity<MultiValueMap<String,String>> request = new HttpEntity<>(map,httpComponent.httpHeaders());
	      ResponseEntity<String> response = httpComponent.restTemplate().postForEntity(
	    		  KeycloakServerUrl + "/protocol/openid-connect/token", 
	    		  request, String.class);
		return ResponseEntity.ok(response.getBody());
	}

}
