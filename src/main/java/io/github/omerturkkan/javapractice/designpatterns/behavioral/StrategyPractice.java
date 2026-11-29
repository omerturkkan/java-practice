package io.github.omerturkkan.javapractice.designpatterns.behavioral;

public class StrategyPractice {

    interface DiscountStrategy {
        double apply(double total);
    }

    static class NoDiscount implements DiscountStrategy {
        @Override
        public double apply(double total) {
            return total;
        }
    }

    static class PercentageDiscount implements DiscountStrategy {
        private final double percent;

        PercentageDiscount(double percent) {
            this.percent = percent;
        }

        @Override
        public double apply(double total) {
            return total - total * percent / 100;
        }
    }

    static class FixedDiscount implements DiscountStrategy {
        private final double amount;

        FixedDiscount(double amount) {
            this.amount = amount;
        }

        @Override
        public double apply(double total) {
            return Math.max(0, total - amount);
        }
    }

    // the cart doesn't care how the discount is calculated, it just uses the strategy it was given
    static class ShoppingCart {
        private double total;
        private DiscountStrategy discount = new NoDiscount();

        void add(double price) {
            total += price;
        }

        void setDiscount(DiscountStrategy discount) {
            this.discount = discount;
        }

        double checkout() {
            return discount.apply(total);
        }
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.add(400);
        cart.add(600);

        System.out.printf("No discount   : %.2f TL%n", cart.checkout());

        cart.setDiscount(new PercentageDiscount(20));
        System.out.printf("20%% off       : %.2f TL%n", cart.checkout());

        cart.setDiscount(new FixedDiscount(150));
        System.out.printf("150 TL off    : %.2f TL%n", cart.checkout());
    }
}
