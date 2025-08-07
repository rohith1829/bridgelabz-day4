package toll_system;

public class Truck extends Vehicle {
    public Truck(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getTollAmount() {
        return 100.0;
    }
}
