package com.travelEcom.TravelEco.Controller.flight;

import com.travelEcom.TravelEco.Entity.flight.dtos.FlightRequest;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightResponse;
import com.travelEcom.TravelEco.Service.flight.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/travelgo/flights")
@CrossOrigin("*")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @PostMapping("/addFlight")
    public ResponseEntity<FlightResponse> addFlight(@RequestBody FlightRequest flightRequest){
        return ResponseEntity.ok(this.flightService.addFlight(flightRequest));
    }

}
