import java.util.Objects;

public class Ingredient {
    public String name;
    public double price;
    public int calories;
    public String category;
    public boolean required;

    public Ingredient(String name, double price, int calories, String category, boolean required) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.category = category;
        this.required = required;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getCalories() {
        return calories;
    }

    public String getCategory() {
        return category;
    }

    public boolean isRequired() {
        return required;
    }

    @Override
    public String toString() {
        String reqTag = required ? " [Required]" : "";
        return String.format("%s (%s) - RM%.2f | %d kcal%s", name, category, price, calories, reqTag);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ingredient other = (Ingredient) obj;
        return this.name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}