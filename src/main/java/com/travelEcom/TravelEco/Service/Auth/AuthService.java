package com.travelEcom.TravelEco.Service.Auth;

import com.travelEcom.TravelEco.Dto.Auth.LoginRequest;
import com.travelEcom.TravelEco.Dto.Auth.LoginResponse;
import com.travelEcom.TravelEco.Dto.Auth.SignupRequest;

public interface AuthService {
    String signup(SignupRequest request);
    LoginResponse login(LoginRequest request);
}
