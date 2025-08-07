package restaurant_system;

public class Pasta extends FoodItem {
    public Pasta() {
        super("Pasta", 180.0, 12);
    }

    @Override
    public void showIngredients() {
        System.out.println("Ingredients: Pasta, Cream, Garlic, Veggies, Cheese");
    }
}
