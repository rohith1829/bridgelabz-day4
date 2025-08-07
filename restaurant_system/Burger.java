package restaurant_system;

public class Burger extends FoodItem {
    public Burger() {
        super("Burger", 150.0, 10);
    }

    @Override
    public void showIngredients() {
        System.out.println("Ingredients: Bun, Patty, Lettuce, Sauce, Cheese");
    }
}
