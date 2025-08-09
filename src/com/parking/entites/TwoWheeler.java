package com.parking.entites;



import java.time.Duration;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String vehicleNumber, String ownerName, String mobileNumber) {
        super(vehicleNumber, ownerName, mobileNumber);
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours = Math.max(1, duration.toHours());
        return hours * 10.0; // ₹10 per hour
    }
}
