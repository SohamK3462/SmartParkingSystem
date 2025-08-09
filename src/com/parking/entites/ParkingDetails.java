package com.parking.entites;



import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    private static final DateTimeFormatter DISPLAY_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ParkingDetails(Vehicle vehicle, String slot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slot = slot;
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() { return vehicle; }
    public String getSlot() { return slot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getFee() { return fee; }

    public Duration endParkingAndGetDuration(LocalDateTime exit) {
        this.exitTime = exit;
        Duration d = Duration.between(entryTime, exit);
        this.fee = vehicle.calculateFee(d);
        return d;
    }

    public String formattedEntry() { return entryTime.format(DISPLAY_FMT); }
    public String formattedExit() { return exitTime == null ? "-" : exitTime.format(DISPLAY_FMT); }

    @Override
    public String toString() {
        return vehicle.toString() + " | Slot: " + slot + " | Entry: " + formattedEntry() +
                (exitTime == null ? "" : (" | Exit: " + formattedExit() + " | Fee: ₹" + fee));
    }
}
