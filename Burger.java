import java.util.*;
import java.util.*;

public class Burger {
    public String name;
    public List<Ingredient> ingredients;

    public Burger(String name) {
        this.name = name;
        this.ingredients = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Ingredient> getIngredients() {
        return new ArrayList<>(ingredients);
    }

    public boolean hasIngredient(Ingredient ingredient) {
        return ingredients.contains(ingredient);
    }

    public boolean addIngredient(Ingredient ingredient) {
        if (ingredient == null || hasIngredient(ingredient)) {
            return false;
        }
        ingredients.add(ingredient);
        return true;
    }

    public String removeIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            return "No ingredient selected.";
        }
        if (ingredient.isRequired()) {
            return "Cannot remove required ingredient: " + ingredient.getName();
        }
        if (ingredients.remove(ingredient)) {
            return "Removed: " + ingredient.getName();
        }
        return "Ingredient not found in burger.";
    }

    public double calculateTotalPrice() {
        double total = 0.0;
        for (Ingredient item : ingredients) {
            total += item.getPrice();
        }
        return total;
    }

    public int calculateTotalCalories() {
        int total = 0;
        for (Ingredient item : ingredients) {
            total += item.getCalories();
        }
        return total;
    }

    public String getBurgerInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Burger: ").append(name).append("\n");
        sb.append("Ingredients:\n");
        for (Ingredient item : ingredients) {
            sb.append("  - ").append(item.getName())
              .append(String.format(" (RM%.2f, %d kcal)\n", item.getPrice(), item.getCalories()));
        }
        return sb.toString();
    }

    public static Burger createStandardBurger(String burgerType) {
        Burger burger = new Burger(burgerType);
        burger.addIngredient(new Ingredient("Bun", 2.00, 150, "Bun", true));

        switch (burgerType) {
            case "Beef Burger":
                burger.addIngredient(new Ingredient("Beef Patty", 6.50, 280, "Patty", true));
                burger.addIngredient(new Ingredient("Cheese", 1.50, 110, "Dairy", false));
                burger.addIngredient(new Ingredient("Veg", 0.80, 10, "Vegetable", false));
                break;
            case "Chicken Burger":
                burger.addIngredient(new Ingredient("Chicken Patty", 5.50, 220, "Patty", true));
                burger.addIngredient(new Ingredient("Mayonnaise", 0.70, 90, "Sauce", false));
                burger.addIngredient(new Ingredient("Veg", 0.80, 10, "Vegetable", false));
                break;
            case "Fish Burger":
                burger.addIngredient(new Ingredient("Fish Patty", 6.00, 240, "Patty", true));
                burger.addIngredient(new Ingredient("Mayonnaise", 0.70, 90, "Sauce", false));
                break;
        }
        return burger;
    }
}