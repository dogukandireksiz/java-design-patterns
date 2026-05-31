//Target Interface
public interface LocalPayment {
    void pay(double tlAmount);
}

//Concrete Target
class BankalarArasiOdeme implements LocalPayment{
    @Override
    public void pay(double tlAmount) {
        System.out.println("[Yerel Banka] " + tlAmount + " TL tahsil edildi.");
    }
}


//Adaptee
class GlobalStripeService{
    void chargeInDollars(double dollarAmount){
        System.out.println("[Stripe] " + dollarAmount + " USD basariyle çekildi.");
    }
}

//Adapter
class StripeAdapter implements LocalPayment{
    GlobalStripeService globalStripeService;
    public StripeAdapter(GlobalStripeService globalStripeService){
        this.globalStripeService = globalStripeService;
    }

    @Override
    public void pay(double tlAmount) {
        //Dolar kuru = 35.0
        double kur = 35.0;
        double dollar = tlAmount/kur;
        globalStripeService.chargeInDollars(dollar);
    }
}