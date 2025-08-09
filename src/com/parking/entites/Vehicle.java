package com.parking.entites;



import java.time.Duration;

public abstract class Vehicle {
    protected String vehicleNumber;
    protected String ownerName;
    protected String mobileNumber;

    public Vehicle(String vehicleNumber, String ownerName, String mobileNumber) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.mobileNumber = mobileNumber;
    }

    public String getVehicleNumber() { return vehicleNumber; }
    public String getOwnerName() { return ownerName; }
    public String getMobileNumber() { return mobileNumber; }

    public abstract double calculateFee(Duration duration);

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vehicle)) return false;
        Vehicle other = (Vehicle) obj;
        return vehicleNumber != null && vehicleNumber.equals(other.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return vehicleNumber == null ? 0 : vehicleNumber.hashCode();
    }

    @Override
    public String toString() {
        return vehicleNumber + " (" + this.getClass().getSimpleName() + ")";
    }
}
