package com.travelEcom.TravelEco.Service;

import com.travelEcom.TravelEco.Entity.UserSignUp;
import com.travelEcom.TravelEco.Entity.Users;

public interface UserService {
    Users userLogin(String name, String password);
    Users signUp(Users users);



}
