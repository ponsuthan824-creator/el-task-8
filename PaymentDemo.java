// Payment interface
interface Payment {
    void pay(double amount);
}
class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount");
            return;
        }
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}
class UpiPayment implements Payment {

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount");
            return;
        }
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}
class WalletPayment implements Payment {

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount");
            return;
        }
        System.out.println("Paid ₹" + amount + " using Wallet");
    }
}
public class PaymentDemo {

    // Method to switch payment modes dynamically
    static void makePayment(Payment payment, double amount) {
        System.out.println("Processing payment...");
        payment.pay(amount);   // runtime polymorphism
        System.out.println("Payment completed\n");
    }

    public static void main(String[] args) {

        Payment credit = new CreditCardPayment();
        Payment upi = new UpiPayment();
        Payment wallet = new WalletPayment();

        makePayment(credit, 1500);
        makePayment(upi, 500);
        makePayment(wallet, -100); // invalid case
    }
}