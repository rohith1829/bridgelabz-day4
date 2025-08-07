package toll_system;

public abstract class Vehicle {
    private String plateNumber;

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    // Abstract method
    public abstract double getTollAmount();
}
