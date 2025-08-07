package toll_system;

public class Main {
    public static void main(String[] args) {
        TollBooth tollBooth = new TollBooth();

        Vehicle bike = new Bike("KA01AB1234");
        Vehicle car = new Car("KA02CD5678");
        Vehicle truck = new Truck("KA03EF9012");

        tollBooth.processVehicle(bike);
        tollBooth.processVehicle(car);
        tollBooth.processVehicle(truck);

        System.out.println("Total Toll Revenue: ₹" + tollBooth.getTotalRevenue());
    }
}
