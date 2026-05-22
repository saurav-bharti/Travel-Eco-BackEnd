package com.travelEcom.TravelEco.Entity.flight;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="flights")
public class Flight{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String airline;
    private String fromCity;
    private String toCity;
    private double price;
    private int seatAvailable;

    @Override
    public String toString() {
        return "FlightEntity{" +
                "id=" + id +
                ", airlines='" + airline + '\'' +
                ", fromCity='" + fromCity + '\'' +
                ", toCity='" + toCity + '\'' +
                ", price=" + price +
                ", seatAvailable=" + seatAvailable +
                '}';
    }

}
