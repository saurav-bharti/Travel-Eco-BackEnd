package com.travelEcom.TravelEco.Service.flight;

import com.travelEcom.TravelEco.Entity.flight.dtos.FlightRequest;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightResponse;

import java.util.List;

public interface FlightService {
    FlightResponse addFlight(FlightRequest flightRequest);
    List<FlightResponse> getAllFlights();
    List<FlightResponse> searchFlights(String from, String to);
    FlightResponse getFlightById(Long id);
    String deleteFlight(Long id);
}
