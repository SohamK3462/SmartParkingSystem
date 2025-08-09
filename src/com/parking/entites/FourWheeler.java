package com.parking.entites;



import java.time.Duration;

public class FourWheeler extends Vehicle {
    public FourWheeler(String vehicleNumber, String ownerName, String mobileNumber) {
        super(vehicleNumber, ownerName, mobileNumber);
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours = Math.max(1, duration.toHours());
        return hours * 20.0; // ₹20 per hour
    }
}
