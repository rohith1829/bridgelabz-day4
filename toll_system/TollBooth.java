package toll_system;

public class TollBooth {
    private double totalRevenue = 0;

    public void processVehicle(Vehicle v) {
        double toll = v.getTollAmount();
        totalRevenue += toll;

        System.out.println("Vehicle: " + v.getClass().getSimpleName());
        System.out.println("Plate Number: " + v.getPlateNumber());
        System.out.println("Toll Charged: ₹" + toll);
        System.out.println("----------------------------");
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }
}
