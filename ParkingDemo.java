interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }

    double slabCharge(int firstRate, int extraRate) {
        if (parkingHours <= 2) return parkingHours * firstRate;
        return 2 * firstRate + (parkingHours - 2) * extraRate;
    }

    void showVehicle() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        return slabCharge(20, 10);
    }

    public void displayParkingDetails() {
        showVehicle();
        System.out.println("Total Charge: Rs. " + calculateCharge() + "\n");
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        return slabCharge(50, 30);
    }

    public void displayParkingDetails() {
        showVehicle();
        System.out.println("Total Charge: Rs. " + calculateCharge() + "\n");
    }
}

public class ParkingDemo {
    public static void main(String[] args) {
        ParkingCharge p; // interface reference

        p = new TwoWheeler("KA25AB1234", 5);
        p.displayParkingDetails(); // runtime polymorphism

        p = new FourWheeler("KA63M5678", 4);
        p.displayParkingDetails();
    }
}
