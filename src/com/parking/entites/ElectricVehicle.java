package com.parking.entites;


import java.time.Duration;

public class ElectricVehicle extends Vehicle {
    public ElectricVehicle(String vehicleNumber, String ownerName, String mobileNumber) {
        super(vehicleNumber, ownerName, mobileNumber);
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours = Math.max(1, duration.toHours());
        return hours * 5.0; // ₹5 per hour
    }
}
