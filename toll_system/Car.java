package toll_system;

public class Car extends Vehicle {
    public Car(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getTollAmount() {
        return 50.0;
    }
}
