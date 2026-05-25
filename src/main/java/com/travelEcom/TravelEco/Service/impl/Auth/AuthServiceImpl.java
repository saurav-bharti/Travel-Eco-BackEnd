package com.travelEcom.TravelEco.Service.impl.Auth;

import com.travelEcom.TravelEco.Dto.Auth.LoginRequest;
import com.travelEcom.TravelEco.Dto.Auth.LoginResponse;
import com.travelEcom.TravelEco.Dto.Auth.SignupRequest;
import com.travelEcom.TravelEco.Entity.Auth.Users;
import com.travelEcom.TravelEco.Repositoy.Auth.UserRepository;
import com.travelEcom.TravelEco.Security.JwtUtil;
import com.travelEcom.TravelEco.Service.Auth.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private JwtUtil jwtUtil;

    // SIGNUP
    @Override
    public String signup(
            SignupRequest request) {

        Optional<Users> existingUser =
                userRepository.findByEmail(
                        request.getEmail());

        if(existingUser.isPresent()) {

            throw new RuntimeException(
                    "Email Already Exists");
        }

        Users users = new Users();

        users.setName(request.getName());
        users.setEmail(request.getEmail());

        users.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        users.setPhone(request.getPhone());

        userRepository.save(users);

        return "User Registered Successfully";
    }

    // LOGIN
    @Override
    public LoginResponse login(
            LoginRequest request) {

        Users users =
                userRepository.findByEmail(
                                request.getEmail())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invalid Email"));

        boolean isMatched =
                passwordEncoder.matches(
                        request.getPassword(),
                        users.getPassword());

        if(!isMatched) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        String token =
                jwtUtil.generateToken(
                        users.getEmail());

        return new LoginResponse(
                token,
                users.getName(),
                users.getEmail());
    }
}
