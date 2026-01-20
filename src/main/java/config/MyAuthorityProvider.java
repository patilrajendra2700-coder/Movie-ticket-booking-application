package config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import service.UserAuthService;

public class MyAuthorityProvider implements AuthenticationProvider{
    
	@Autowired
	UserAuthService myUserService;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	
	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException{
		
		String username=authentication.getName();
		Object credentials = authentication.getCredentials();
		
		// Handle null or empty credentials
		if (credentials == null) {
			throw new BadCredentialsException("Invalid Credentials");
		}
		
		String userPassword = credentials.toString();
		
		try {
			UserDetails myDbUser = myUserService.loadUserByUsername(username);
			
			if(myDbUser != null && passwordEncoder.matches(userPassword, myDbUser.getPassword())) {
				return new UsernamePasswordAuthenticationToken(username, userPassword, myDbUser.getAuthorities());
			}
			throw new BadCredentialsException("Invalid Credentials");
		} catch (BadCredentialsException e) {
			throw e;
		} catch (Exception e) {
			throw new BadCredentialsException("Invalid Credentials");
		}
	}
	
	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
	}

	
}
