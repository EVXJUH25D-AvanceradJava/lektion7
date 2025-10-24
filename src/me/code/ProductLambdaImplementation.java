package me.code;

import java.util.Scanner;
import java.util.function.Predicate;

public class ProductLambdaImplementation
        implements Predicate<Product> {
    @Override
    public boolean test(Product product) {
        Scanner scanner = new Scanner(System.in);
        return product.getName()
                .toLowerCase()
                .contains(scanner.nextLine());
    }
}
