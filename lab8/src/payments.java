interface IPaymentProcessor {
    void processPayment(double amount);
    void refundPayment(double amount);
}

class InternalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Обработка платежа " + amount + "₸ через внутреннюю систему.");
    }
    public void refundPayment(double amount) {
        System.out.println("Возврат " + amount + "₸ через внутреннюю систему.");
    }
}

class ExternalPaymentSystemA {
    public void makePayment(double amount) {
        System.out.println("Оплата " + amount + "₸ через систему A (KasPay).");
    }
    public void makeRefund(double amount) {
        System.out.println("Возврат " + amount + "₸ через систему A (KasPay).");
    }
}

class ExternalPaymentSystemB {
    public void sendPayment(double amount) {
        System.out.println("Отправка " + amount + "₸ через систему B (QazaqPay).");
    }
    public void processRefund(double amount) {
        System.out.println("Возврат " + amount + "₸ через систему B (QazaqPay).");
    }
}

class PaymentAdapterA implements IPaymentProcessor {
    private ExternalPaymentSystemA sysA;
    public PaymentAdapterA(ExternalPaymentSystemA s) {
        this.sysA = s;
    }
    public void processPayment(double amount) {
        sysA.makePayment(amount);
    }
    public void refundPayment(double amount) {
        sysA.makeRefund(amount);
    }
}

class PaymentAdapterB implements IPaymentProcessor {
    private ExternalPaymentSystemB sysB;
    public PaymentAdapterB(ExternalPaymentSystemB s) {
        this.sysB = s;
    }
    public void processPayment(double amount) {
        sysB.sendPayment(amount);
    }
    public void refundPayment(double amount) {
        sysB.processRefund(amount);
    }
}

class PaymentSelector {
    public static IPaymentProcessor getProcessor(String region, String currency) {
        if (region.equalsIgnoreCase("KZ") && currency.equalsIgnoreCase("KZT")) {
            return new InternalPaymentProcessor();
        } else if (region.equalsIgnoreCase("EU") && currency.equalsIgnoreCase("EUR")) {
            return new PaymentAdapterA(new ExternalPaymentSystemA());
        } else {
            return new PaymentAdapterB(new ExternalPaymentSystemB());
        }
    }
}

public class payments {
    public static void main(String[] args) {
        System.out.println("=== Покупатель Дильназ ===");
        IPaymentProcessor p1 = PaymentSelector.getProcessor("KZ", "KZT");
        p1.processPayment(12000);
        p1.refundPayment(3000);

        System.out.println("\n=== Покупатель Сумая ===");
        IPaymentProcessor p2 = PaymentSelector.getProcessor("EU", "EUR");
        p2.processPayment(25000);
        p2.refundPayment(7000);

        System.out.println("\n=== Покупатель Жеңіс ===");
        IPaymentProcessor p3 = PaymentSelector.getProcessor("US", "USD");
        p3.processPayment(40000);
        p3.refundPayment(10000);
    }
}