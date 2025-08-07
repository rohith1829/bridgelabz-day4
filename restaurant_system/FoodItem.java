package restaurant_system;

public abstract class FoodItem {
    private String name;
    private double price;
    private int prepTime;

    public FoodItem(String name, double price, int prepTime) {
        this.name = name;
        this.price = price;
        this.prepTime = prepTime;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getPrepTime() {
        return prepTime;
    }

    public abstract void showIngredients();
}
