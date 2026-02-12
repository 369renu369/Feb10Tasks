interface PaymentMethod {
    void pay(double amount);
}

class UPIPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}

class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}

class NetBankingPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Net Banking");
    }
}

class PaymentFactory {
    public static PaymentMethod getPayment(String type) {
        if (type.equalsIgnoreCase("UPI"))
            return new UPIPayment();
        else if (type.equalsIgnoreCase("CreditCard"))
            return new CreditCardPayment();
        else if (type.equalsIgnoreCase("NetBanking"))
            return new NetBankingPayment();
        return null;
    }
}

public class Task7 {
    public static void main(String[] args) {
        PaymentMethod p;

        p = PaymentFactory.getPayment("UPI");
        p.pay(1000);

        p = PaymentFactory.getPayment("CreditCard");
        p.pay(2500);

        p = PaymentFactory.getPayment("NetBanking");
        p.pay(5000);
    }
}
