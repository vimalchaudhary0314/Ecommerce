package com.vimal.ecom.services.auth;

import com.vimal.ecom.dto.SignupRequest;
import com.vimal.ecom.dto.UserDto;

public interface AuthService {
	UserDto createUser(SignupRequest signupRequest);

	Boolean hasUserWithEmail(String email);

	void createAdminAccount();
}
