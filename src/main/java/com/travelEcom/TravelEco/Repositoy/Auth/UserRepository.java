package com.travelEcom.TravelEco.Repositoy.Auth;

import com.travelEcom.TravelEco.Entity.Auth.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<Users, Long> {

    Optional<Users> findByNameAndPassword(String name, String password);
}
