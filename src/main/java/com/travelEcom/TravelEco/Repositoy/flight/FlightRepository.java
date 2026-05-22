package com.travelEcom.TravelEco.Repositoy.flight;

import com.travelEcom.TravelEco.Entity.flight.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByFromCityAndToCity(String  fromCity, String toCity);


}
