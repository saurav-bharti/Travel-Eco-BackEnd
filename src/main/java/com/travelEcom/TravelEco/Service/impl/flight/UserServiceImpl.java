package com.travelEcom.TravelEco.Service.impl.flight;

import com.travelEcom.TravelEco.Entity.Auth.Users;
import com.travelEcom.TravelEco.Repositoy.Auth.UserRepository;
import com.travelEcom.TravelEco.Service.Auth.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

//    @Override
//    public Users userLogin(String name,String  password) {
//        return userRepository
//                .findByNameAndPassword(name, password)
//                .orElse(null);
//    }

    @Override
    public Users signUp(Users users) {
        return userRepository.save(users);
    }


}
