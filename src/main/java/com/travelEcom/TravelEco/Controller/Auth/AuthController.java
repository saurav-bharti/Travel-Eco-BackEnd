package com.travelEcom.TravelEco.Controller.Auth;

import com.travelEcom.TravelEco.Dto.Auth.LoginRequest;
import com.travelEcom.TravelEco.Dto.Auth.LoginResponse;
import com.travelEcom.TravelEco.Dto.Auth.SignupRequest;
import com.travelEcom.TravelEco.Service.Auth.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    public AuthService authService;
    // SIGNUP
    @PostMapping("/signup")
    public ResponseEntity<String>
    signup(
            @RequestBody
            SignupRequest request) {

        return ResponseEntity.ok(
                authService.signup(request));
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<LoginResponse>
    login(
            @RequestBody
            LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request));
    }

}
