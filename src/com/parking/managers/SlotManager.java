package com.parking.managers;

//package com.parking.managers;

import com.parking.exceptions.ParkingLotFullException;

import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SlotManager {
    private Queue<String> availableSlots;

    public SlotManager(int totalSlots) {
        availableSlots = new LinkedList<>();
        // Generate P1..Pn
        List<String> slots = IntStream.rangeClosed(1, totalSlots)
                .mapToObj(i -> "P" + i)
                .collect(Collectors.toList());
        availableSlots.addAll(slots);
    }

    public String assignSlot() throws ParkingLotFullException {
        String s = availableSlots.poll();
        if (s == null) throw new ParkingLotFullException("Parking Full");
        return s;
    }

    public void releaseSlot(String slot) {
        if (slot != null) availableSlots.offer(slot);
    }

    public int getAvailableCount() { return availableSlots.size(); }
}