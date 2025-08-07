package restaurant_system;

public class Pizza extends FoodItem {
    public Pizza() {
        super("Pizza", 250.0, 15);
    }

    @Override
    public void showIngredients() {
        System.out.println("Ingredients: Dough, Cheese, Tomato Sauce, Toppings");
    }
}
