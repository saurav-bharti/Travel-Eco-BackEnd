package com.travelEcom.TravelEco.Controller;

import com.travelEcom.TravelEco.Entity.UserSignUp;
import com.travelEcom.TravelEco.Entity.Users;
import com.travelEcom.TravelEco.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/travelgo")
public class UserController {
@Autowired
public UserService userService;

    @PostMapping("/userLogin")
    public ResponseEntity<?> loginUser(@RequestBody Users users) {

        Users user = userService.userLogin(
                users.getName(),
                users.getPassword());

        if(user != null) {

            return ResponseEntity.ok(user);

        } else {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid Name or Password");
        }
    }
    @PostMapping("/userSignup")
    public Users signUp(@RequestBody Users users){
        return this.userService.signUp(users);
    }

}
