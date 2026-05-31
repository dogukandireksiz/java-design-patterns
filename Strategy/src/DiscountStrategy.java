import java.util.ArrayList;
import java.util.List;

public interface DiscountStrategy {
    double applyDiscount(double rawTotal);
}

class FlatRateDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double rawTotal) {
        if(1000 > rawTotal){
            return 0.0;
        }
        return rawTotal - 1000;
    }
}

class PercentageDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double rawTotal) {
        double new1 = (rawTotal*15)%100;
        return rawTotal - new1;
    }
}

class HighSpenderDiscount implements DiscountStrategy{
    protected double threshold;
    protected double discountRate;
    public HighSpenderDiscount(double threshold,double discountRate){
        this.discountRate = discountRate;
        this.threshold = threshold;
    }

    @Override
    public double applyDiscount(double rawTotal) {
        if(rawTotal > threshold){
            double new1 = rawTotal*discountRate%100;
            return rawTotal - new1;
        }
        return rawTotal;
    }
}

class ReservationCart{
    protected DiscountStrategy strategy = null;
    protected List<Double> prices;
    public ReservationCart(List<Double> prices){
        this.prices = prices;
    }

    void addPrice(double price){
        prices.add(price);
    }
    void setStrategy(DiscountStrategy strategy){
        this.strategy = strategy;
    }
    double getFinalPrice(){
        double sum = 0;
        for(double a : prices){
            sum = sum + a;
        }
        if(strategy != null){
            strategy.applyDiscount(sum);
        }
        return sum;
    }
}