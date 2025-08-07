package restaurant_system;

public class Order {
    public void placeOrder(FoodItem item) {
        System.out.println("Order Placed: " + item.getName());
        System.out.println("Price: ₹" + item.getPrice());
        System.out.println("Preparation Time: " + item.getPrepTime() + " minutes");
        item.showIngredients();
        System.out.println("-----------------------------");
    }
}
