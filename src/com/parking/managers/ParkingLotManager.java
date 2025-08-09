package com.parking.managers;

import com.parking.entites.*;
import com.parking.exceptions.*;
import com.parking.utils.RegexValidator;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingLotManager {
    private SlotManager slotManager;
    // active vehicleNumber -> ParkingDetails
    private Map<String, ParkingDetails> activeMap = new HashMap<>();
    // history: vehicleNumber -> list of parking details
    private Map<String, List<ParkingDetails>> history = new HashMap<>();
    // to avoid duplicates quickly
    private Set<String> currentSet = new HashSet<>();

    public ParkingLotManager(int totalSlots) {
        this.slotManager = new SlotManager(totalSlots);
    }

    /**
     * Accepts vehicleType as string: "2W", "4W", "E" or full class name
     */
    public synchronized ParkingDetails parkVehicle(String vType, String vehicleNumber, String ownerName, String mobile)
            throws InvalidVehicleNumberException, InvalidMobileNumberException, ParkingLotFullException {

        // validations
        RegexValidator.validateVehicleNumber(vehicleNumber);
        RegexValidator.validateMobile(mobile);
        if (ownerName == null || !ownerName.matches(RegexValidator.NAME_REGEX)) {
            throw new IllegalArgumentException("Owner name invalid.");
        }

        if (currentSet.contains(vehicleNumber)) {
            throw new IllegalArgumentException("Vehicle already parked: " + vehicleNumber);
        }

        Vehicle vehicle;
        switch (vType.toUpperCase()) {
            case "2W":
            case "TWOWHEELER":
                vehicle = new TwoWheeler(vehicleNumber, ownerName, mobile);
                break;
            case "4W":
            case "FOURWHEELER":
                vehicle = new FourWheeler(vehicleNumber, ownerName, mobile);
                break;
            case "E":
            case "ELECTRIC":
                vehicle = new ElectricVehicle(vehicleNumber, ownerName, mobile);
                break;
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + vType);
        }

        String slot = slotManager.assignSlot();
        ParkingDetails details = new ParkingDetails(vehicle, slot, LocalDateTime.now());
        activeMap.put(vehicleNumber, details);
        currentSet.add(vehicleNumber);
        // add to history structure (will fill exit later)
        history.computeIfAbsent(vehicleNumber, k -> new ArrayList<>()).add(details);
        return details;
    }

    public synchronized ParkingDetails exitVehicle(String vehicleNumber)
            throws VehicleNotFoundException {
        ParkingDetails details = activeMap.get(vehicleNumber);
        if (details == null) throw new VehicleNotFoundException("Vehicle not found in active parking: " + vehicleNumber);

        LocalDateTime exit = LocalDateTime.now();
        Duration duration = details.endParkingAndGetDuration(exit);
        // free slot
        slotManager.releaseSlot(details.getSlot());
        activeMap.remove(vehicleNumber);
        currentSet.remove(vehicleNumber);
        // details already added to history list earlier; exit and fee updated by endParkingAndGetDuration
        return details;
    }

    // Admin queries
    public List<ParkingDetails> getCurrentlyParked() {
        return new ArrayList<>(activeMap.values());
    }

    public int getTotalVehicleCount() {
        return history.size();
    }

    public long countByType(Class<? extends Vehicle> cls) {
        return history.values().stream()
                .flatMap(List::stream)
                .map(ParkingDetails::getVehicle)
                .filter(v -> cls.isAssignableFrom(v.getClass()))
                .count();
    }

    public List<ParkingDetails> twoWheelersParkedMoreThanHours(long hours) {
        LocalDateTime now = LocalDateTime.now();
        return activeMap.values().stream()
                .filter(pd -> pd.getVehicle() instanceof TwoWheeler)
                .filter(pd -> Duration.between(pd.getEntryTime(), now).toHours() > hours)
                .collect(Collectors.toList());
    }

    // per-user history (by vehicle number)
    public List<ParkingDetails> getHistoryForVehicle(String vehicleNumber) {
        return history.getOrDefault(vehicleNumber, Collections.emptyList());
    }

    public int getAvailableSlotsCount() {
        return slotManager.getAvailableCount();
    }
}
