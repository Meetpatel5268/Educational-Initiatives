interface PaymentProcess {
    void pay(int amount);
}

class CardPayment implements PaymentProcess {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}

class WalletPayment implements PaymentProcess {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Wallet");
    }
}

class Order {
    private PaymentProcess paymentProcess;
    public Order(PaymentProcess paymentProcess) {
        this.paymentProcess = paymentProcess;
    }
    public void checkout(int amount) {
        paymentProcess.pay(amount);
    }
}

public class Behavioral1_StrategyDemo {
    public static void main(String[] args) {
        Order order1 = new Order(new CardPayment());
        order1.checkout(500);
        Order order2 = new Order(new WalletPayment());
        order2.checkout(300);
    }
}


// Allows selecting different payment methods (Card/Wallet) at runtime without changing the checkout process.