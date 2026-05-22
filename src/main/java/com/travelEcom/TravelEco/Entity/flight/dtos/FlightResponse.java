package com.travelEcom.TravelEco.Entity.flight.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class FlightResponse {
    private Long id;
    private String airline;
    private String fromCity;
    private String toCity;
    private double price;
    private int seatAvailable;

    @Override
    public String toString() {
        return "FlightResponse{" +
                "id=" + id +
                ", airline='" + airline + '\'' +
                ", fromCity='" + fromCity + '\'' +
                ", toCity='" + toCity + '\'' +
                ", price=" + price +
                ", seatAvailable=" + seatAvailable +
                '}';
    }
}
