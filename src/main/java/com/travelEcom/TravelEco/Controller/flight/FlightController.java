package com.travelEcom.TravelEco.Controller.flight;

import com.travelEcom.TravelEco.Entity.flight.dtos.FlightRequest;
import com.travelEcom.TravelEco.Entity.flight.dtos.FlightResponse;
import com.travelEcom.TravelEco.Service.flight.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/travelgo/flights")
@CrossOrigin("*")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @PostMapping("/addFlight")
    public ResponseEntity<FlightResponse> addFlight(@RequestBody FlightRequest flightRequest) {
        return ResponseEntity.ok(this.flightService.addFlight(flightRequest));
    }

    @GetMapping("/allFlights")
    public ResponseEntity<List<FlightResponse>> getAllFlight() {
        return ResponseEntity.ok(this.flightService.getAllFlights());
    }

    @GetMapping("/searchFlights")
    public ResponseEntity<List<FlightResponse>> searchFLights(@RequestParam String from, @RequestParam String to) {
        return ResponseEntity.ok(this.flightService.searchFlights(from, to));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> getFLightByid(@PathVariable Long id) {
        return ResponseEntity.ok(this.flightService.getFlightById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFlight(@PathVariable Long id) {
        return ResponseEntity.ok(this.flightService.deleteFlight(id));
    }

}
