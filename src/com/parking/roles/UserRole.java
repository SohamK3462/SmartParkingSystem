package com.parking.roles;

import com.parking.entites.ParkingDetails;
import com.parking.exceptions.*;
import com.parking.managers.ParkingLotManager;

import java.util.List;

public class UserRole implements Role {
    private ParkingLotManager manager;

    public UserRole(ParkingLotManager manager) { this.manager = manager; }

    @Override
    public String getRoleName() { return "USER"; }

    public ParkingDetails park(String type, String vehicleNumber, String ownerName, String mobile)
            throws InvalidVehicleNumberException, InvalidMobileNumberException, ParkingLotFullException {
        return manager.parkVehicle(type, vehicleNumber, ownerName, mobile);
    }

    public ParkingDetails unpark(String vehicleNumber) throws VehicleNotFoundException {
        return manager.exitVehicle(vehicleNumber);
    }

    public List<ParkingDetails> viewHistory(String vehicleNumber) {
        return manager.getHistoryForVehicle(vehicleNumber);
    }
}
