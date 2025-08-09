package com.parking.roles;

import com.parking.entites.ParkingDetails;
import com.parking.entites.TwoWheeler;
import com.parking.managers.ParkingLotManager;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AdminRole implements Role {
    private ParkingLotManager manager;

    public AdminRole(ParkingLotManager manager) {
        this.manager = manager;
    }

    @Override
    public String getRoleName() { return "ADMIN"; }

    public void viewCurrentlyParked() {
        List<ParkingDetails> list = manager.getCurrentlyParked();
        if (list.isEmpty()) {
            System.out.println("No vehicles currently parked.");
            return;
        }
        list.forEach(pd -> System.out.println(pd.toString()));
    }

    public void generateReport() {
        System.out.println("[Admin Report]");
        System.out.println("- Available slots: " + manager.getAvailableSlotsCount());
        System.out.println("- Total (ever) parked vehicles (unique): " + manager.getTotalVehicleCount());

        long twCount = manager.countByType(TwoWheeler.class);
        System.out.println("- TwoWheelers (ever): " + twCount);

        long fourCount = manager.countByType(com.parking.entites.FourWheeler.class);
        System.out.println("- FourWheelers (ever): " + fourCount);

        long eCount = manager.countByType(com.parking.entites.ElectricVehicle.class);
        System.out.println("- Electric (ever): " + eCount);

        System.out.println("- 2-Wheelers parked currently > 3 hours:");
        List<ParkingDetails> long2W = manager.twoWheelersParkedMoreThanHours(3);
        long2W.forEach(pd -> System.out.println("  * " + pd.toString()));
    }

    // extra filtered reports using Stream API
    public Map<String, Long> countPerType() {
        return Map.of(
                "TwoWheeler", manager.countByType(com.parking.entites.TwoWheeler.class),
                "FourWheeler", manager.countByType(com.parking.entites.FourWheeler.class),
                "Electric", manager.countByType(com.parking.entites.ElectricVehicle.class)
        );
    }
}
