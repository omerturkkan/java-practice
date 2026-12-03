package io.github.omerturkkan.javapractice.designpatterns.behavioral;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShippingStrategyPractice {

    @FunctionalInterface
    interface ShippingStrategy {
        double cost(double weightKg);
    }

    // same pattern as StrategyPractice, but the strategies are lambdas instead of classes
    static double calculate(double weightKg, ShippingStrategy strategy) {
        return strategy.cost(weightKg);
    }

    public static void main(String[] args) {
        Map<String, ShippingStrategy> options = new LinkedHashMap<>();
        options.put("Standard", kg -> 30 + kg * 5);
        options.put("Express", kg -> 60 + kg * 8);
        options.put("Store pickup", kg -> 0);

        double weight = 3.5;
        System.out.println("Package weight: " + weight + " kg");

        options.forEach((name, strategy) ->
                System.out.printf("%-13s: %.2f TL%n", name, calculate(weight, strategy)));
    }
}
