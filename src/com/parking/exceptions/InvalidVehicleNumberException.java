package com.parking.exceptions;

public class InvalidVehicleNumberException extends RuntimeException {
    public InvalidVehicleNumberException(String message) {
        super(message);
    }
}
