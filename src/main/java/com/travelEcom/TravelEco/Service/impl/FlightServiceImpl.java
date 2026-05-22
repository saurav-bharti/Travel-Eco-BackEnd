package com.travelEcom.TravelEco.Service.impl;

import com.travelEcom.TravelEco.Entity.flight.Flight;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightRequest;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightResponse;
import com.travelEcom.TravelEco.Repositoy.flight.FlightRepository;
import com.travelEcom.TravelEco.Service.flight.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    public FlightRepository flightRepository;

    @Override
    public FlightResponse addFlight(FlightRequest flightRequest) {
        Flight flight= new Flight();
        flight.setAirline(flightRequest.getAirline());
        flight.setFromCity(flightRequest.getFromCity());
        flight.setToCity(flightRequest.getToCity());
        flight.setPrice(flightRequest.getPrice());
        flight.setSeatAvailable(flightRequest.getSeatAvailable());
        Flight saved= flightRepository.save(flight);

        FlightResponse  flightResponse = new FlightResponse();
        flightResponse.setId(saved.getId());
        flightResponse.setAirline(saved.getAirline());
        flightResponse.setFromCity(saved.getFromCity());
        flightResponse.setToCity(saved.getToCity());
        flightResponse.setPrice(saved.getPrice());
        flightResponse.setSeatAvailable(saved.getSeatAvailable());
        return flightResponse;
    }

    @Override
    public List<FlightResponse> getAllFlights() {

        return List.of();
    }

    @Override
    public List<FlightResponse> searchFlights(String from, String to) {
        return List.of();
    }

    @Override
    public FlightResponse getFlightById(Long id) {
        return null;
    }

    @Override
    public String deleteFlight(Long id) {
        return "";
    }
}
