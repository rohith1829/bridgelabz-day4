package restaurant_system;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        FoodItem pizza = new Pizza();
        FoodItem burger = new Burger();
        FoodItem pasta = new Pasta();

        order.placeOrder(pizza);
        order.placeOrder(burger);
        order.placeOrder(pasta);
    }
}
