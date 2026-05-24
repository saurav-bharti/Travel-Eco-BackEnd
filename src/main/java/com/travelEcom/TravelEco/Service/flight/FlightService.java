package com.travelEcom.TravelEco.Service.flight;

import com.travelEcom.TravelEco.Dto.fight.FlightRequest;
import com.travelEcom.TravelEco.Dto.fight.FlightResponse;

import java.util.List;

public interface FlightService {
    FlightResponse addFlight(FlightRequest flightRequest);
    List<FlightResponse> getAllFlights();
    List<FlightResponse> searchFlights(String from, String to);
    FlightResponse getFlightById(Long id);
    String deleteFlight(Long id);
}
