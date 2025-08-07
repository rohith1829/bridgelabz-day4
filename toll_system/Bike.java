package toll_system;

public class Bike extends Vehicle {
    public Bike(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getTollAmount() {
        return 30.0;
    }
}
