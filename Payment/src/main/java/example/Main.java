package example;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // Pay using Credit Card
        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(100);

        // Pay using PayPal
        cart.setPaymentStrategy(new PayPalPayment());
        cart.checkout(200);

        // Pay using Cryptocurrency
        cart.setPaymentStrategy(new CryptoPayment());
        cart.checkout(300);
    }
}