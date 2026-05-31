// 2 Numaralı Alan: Strategy Interface
public interface PaymentStrategy {
    void pay(double amount);
}

// 3 Numaralı Alan: Concrete Strategy
class CreditCarPayment implements PaymentStrategy{
    private String cardNumber;
    private String cardHolderName;

    public CreditCarPayment(String cardNumber,String cardHolderName){
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public void pay(double amount) {
        System.out.println(amount + " TL, Kredi Kartı (" + cardHolderName + ") ile ödndi");

    }
}

// 3 Numaralı Alan: Concrete Strategy 2
class CryptoPayment implements PaymentStrategy{
    private String walletAddress;

    public CryptoPayment(String walletAddress){
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) {
        System.out.println(amount + " TL, Kripto Cüzdanı (" + walletAddress + ") ile ödendi");
    }
}

class OrderPaymentService{
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void processOrder(double amount){
        if(paymentStrategy == null){
            throw new RuntimeException();
        }

        paymentStrategy.pay(amount);
    }
}

//class Main{
//    public static void main(String[] args){
//        OrderPaymentService paymentService = new OrderPaymentService();
//        double amount = 2500.0;
//
//        PaymentStrategy creditCard = new CreditCarPayment();
//        paymentService.setPaymentStrategy(creditCard);
//        paymentService.processOrder(amount);
//
//        PaymentStrategy crypto = new CryptoPayment();
//        paymentService.setPaymentStrategy(crypto);
//        paymentService.processOrder(amount);
//    }
//}

