package me.code;

public class Product {

    private final String name;
    private final String description;
    private final double price;
    private final String category;
    private final boolean onSale;

    public Product(String name, String description, double price, String category, boolean onSale) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.onSale = onSale;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public boolean isOnSale() {
        return onSale;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", onSale=" + onSale +
                '}';
    }
}
