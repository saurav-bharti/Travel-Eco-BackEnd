package com.travelEcom.TravelEco.Service.impl;

import com.travelEcom.TravelEco.Entity.flight.Flight;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightRequest;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightResponse;
import com.travelEcom.TravelEco.Repositoy.flight.FlightRepository;
import com.travelEcom.TravelEco.Service.flight.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
        List<Flight> flights= flightRepository.findAll();
        List<FlightResponse> responses= new ArrayList<>();
        for(Flight flight: flights){
            FlightResponse response = new FlightResponse();
            response.setId(flight.getId());
            response.setAirline(flight.getAirline());
            response.setFromCity(flight.getFromCity());
            response.setToCity(flight.getToCity());
            response.setPrice(flight.getPrice());
            response.setSeatAvailable(flight.getSeatAvailable());
            responses.add(response);
        }
      return responses;
    }
     //Search Flights

    @Override
    public List<FlightResponse> searchFlights(String from, String to) {
        List<Flight> flights= flightRepository.findByFromCityAndToCity(from, to);
        List<FlightResponse> responses= new ArrayList<>();
        for(Flight flight: flights){
            FlightResponse response = new FlightResponse();
            response.setId(flight.getId());
            response.setAirline(flight.getAirline());
            response.setFromCity(flight.getFromCity());
            response.setToCity(flight.getToCity());
            response.setPrice(flight.getPrice());
            response.setSeatAvailable(flight.getSeatAvailable());
            responses.add(response);
        }
        return responses;
    }

    @Override
    public FlightResponse getFlightById(Long id) {
        Flight flight = flightRepository.findById(id).orElseThrow(()-> new RuntimeException("Flight not Found"));
        FlightResponse response= new FlightResponse();
        response.setId(flight.getId());
        response.setAirline(flight.getAirline());
        response.setFromCity(flight.getFromCity());
        response.setToCity(flight.getToCity());
        response.setSeatAvailable(flight.getSeatAvailable());

        return response;
    }

    @Override
    public String deleteFlight(Long id) {
        flightRepository.deleteById(id);
        return  "Flights deleted Successfully";

    }
}
