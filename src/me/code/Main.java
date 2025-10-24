package me.code;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {

    public static List<Product> products = new ArrayList<>();

    public static void main(String[] args) {
        products.add(new Product(
                "Wireless Bluetooth Headphones",
                "Premium noise-cancelling headphones with 30-hour battery life",
                129.99,
                "Electronics",
                true
        ));

        products.add(new Product(
                "Organic Green Tea",
                "100% organic loose leaf green tea from Japan",
                15.99,
                "Food & Beverage",
                false
        ));

        products.add(new Product(
                "Yoga Mat",
                "Non-slip exercise mat with carrying strap, 6mm thickness",
                34.99,
                "Sports & Fitness",
                true
        ));

        products.add(new Product(
                "Stainless Steel Water Bottle",
                "Insulated 32oz water bottle, keeps drinks cold for 24 hours",
                24.99,
                "Home & Kitchen",
                false
        ));

        products.add(new Product(
                "USB-C Charging Cable",
                "Braided 6-foot fast charging cable compatible with most devices",
                12.99,
                "Electronics",
                true
        ));

        products.add(new Product(
                "Hardcover Journal",
                "Leather-bound lined journal with 200 pages",
                18.50,
                "Office Supplies",
                false
        ));

        products.add(new Product(
                "Running Shoes",
                "Lightweight athletic shoes with memory foam insole",
                89.99,
                "Sports & Fitness",
                true
        ));

        products.add(new Product(
                "Coffee Maker",
                "Programmable 12-cup drip coffee maker with thermal carafe",
                79.99,
                "Home & Kitchen",
                false
        ));

        products.add(new Product(
                "Desk Lamp",
                "LED desk lamp with adjustable brightness and USB charging port",
                39.99,
                "Home & Office",
                true
        ));

        products.add(new Product(
                "Protein Powder",
                "Whey protein isolate, chocolate flavor, 2lb container",
                49.99,
                "Health & Wellness",
                false
        ));

        products.add(new Product(
                "Mechanical Keyboard",
                "RGB backlit mechanical gaming keyboard with blue switches",
                119.99,
                "Electronics",
                true
        ));

        products.add(new Product(
                "Canvas Backpack",
                "Vintage style backpack with laptop compartment, 20L capacity",
                54.99,
                "Bags & Accessories",
                false
        ));

        products.add(new Product(
                "Essential Oil Diffuser",
                "Ultrasonic aromatherapy diffuser with color-changing LED lights",
                29.99,
                "Home & Wellness",
                true
        ));

        products.add(new Product(
                "Cookbook",
                "Mediterranean diet cookbook with 150 recipes",
                22.95,
                "Books",
                false
        ));

        products.add(new Product(
                "Resistance Bands Set",
                "Set of 5 latex resistance bands with handles and door anchor",
                24.99,
                "Sports & Fitness",
                true
        ));

        products.add(new Product(
                "Sunglasses",
                "Polarized UV400 protection sunglasses with metal frame",
                45.00,
                "Fashion & Accessories",
                false
        ));

        products.add(new Product(
                "Portable Phone Charger",
                "20000mAh power bank with dual USB ports and LED display",
                32.99,
                "Electronics",
                true
        ));

        products.add(new Product(
                "Indoor Plant",
                "Potted snake plant in ceramic planter, low maintenance",
                28.99,
                "Home & Garden",
                false
        ));

        products.add(new Product(
                "Bluetooth Speaker",
                "Waterproof portable speaker with 360-degree sound, 12-hour battery",
                59.99,
                "Electronics",
                true
        ));

        products.add(new Product(
                "Scented Candle Set",
                "Set of 3 soy wax candles in lavender, vanilla, and eucalyptus scents",
                34.99,
                "Home & Decor",
                false
        ));

        List<Product> searchResults = searchProductsOld("Phone", 1000, 100);

        // Denna
        List<Product> searchResultsWithName =
                searchProductsWithLambda(product -> {
                    Scanner scanner = new Scanner(System.in);
                    return product.getName()
                            .toLowerCase()
                            .contains(scanner.nextLine());
                });

        // Och denna är exakt samma sak
        List<Product> searchResultsWithName2 =
                searchProductsWithLambda(new ProductLambdaImplementation());

        List<Product> searchResultsWithPrice = searchProductsWithLambda(product -> product.getPrice() <= 5000);

        for (Product product : searchResults) {
            System.out.println(product);
        }
    }

    public static List<Product> searchProductsOld(String name, double maxPrice, double minPrice) {
        name = name.toLowerCase();

        List<Product> searchResults = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(name) && (product.getPrice() >= minPrice && product.getPrice() <= maxPrice)) {
                searchResults.add(product);
            }
        }

        return searchResults;
    }

    public static List<Product> searchProductsWithLambda(Predicate<Product> predicate) {
        List<Product> searchResults = new ArrayList<>();
        for (Product product : products) {
            if (predicate.test(product)) {
                searchResults.add(product);
            }
        }

        return searchResults;
    }

}