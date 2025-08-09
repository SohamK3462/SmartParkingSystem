package com.parking.utils;

//package com.parking.utils;

import com.parking.exceptions.InvalidMobileNumberException;
import com.parking.exceptions.InvalidVehicleNumberException;

public class RegexValidator {
    // Owner name: alphabets and space
    public static final String NAME_REGEX = "^[A-Za-z ]+$";
    // Vehicle number example format: MH12AB1234 -> 2 letters, 2 digits, 2 letters, 4 digits
    public static final String VEHICLE_REGEX = "^[A-Z]{2}\\d{2}[A-Z]{2}\\d{4}$";
    // Mobile 10 digits
    public static final String MOBILE_REGEX = "^\\d{10}$";

    public static void validateName(String name) throws IllegalArgumentException {
        if (name == null || !name.matches(NAME_REGEX)) {
            throw new IllegalArgumentException("Owner name invalid. Alphabets and spaces only.");
        }
    }

    public static void validateVehicleNumber(String vehicleNumber) throws InvalidVehicleNumberException {
        if (vehicleNumber == null || !vehicleNumber.matches(VEHICLE_REGEX)) {
            throw new InvalidVehicleNumberException("Invalid vehicle number. Expected format: XX00XX0000 (e.g. MH12AB1234).");
        }
    }

    public static void validateMobile(String mobile) throws InvalidMobileNumberException {
        if (mobile == null || !mobile.matches(MOBILE_REGEX)) {
            throw new InvalidMobileNumberException("Invalid mobile number. Must be 10 digits.");
        }
    }
}
