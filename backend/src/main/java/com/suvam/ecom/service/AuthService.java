package com.suvam.ecom.service;

import com.suvam.ecom.payload.AuthenticationResult;
import com.suvam.ecom.payload.UserResponse;
import com.suvam.ecom.security.request.LoginRequest;
import com.suvam.ecom.security.request.SignupRequest;
import com.suvam.ecom.security.response.MessageResponse;
import com.suvam.ecom.security.response.UserInfoResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {
    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(SignupRequest signUpRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();

    UserResponse getAllSellers(Pageable pageable);
}
