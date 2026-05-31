import java.math.RoundingMode;

//Component Interface
public interface RoomReservation {
    String getDescription();
    double getCost();
}

//Concrete Components
class StandardRoom implements RoomReservation{

    @Override
    public String getDescription() {
        return "Standart Oda";
    }

    @Override
    public double getCost() {
        return 1500.0;
    }
}

class SuiteRoom implements RoomReservation{

    @Override
    public String getDescription() {
        return "Suit Oda";
    }

    @Override
    public double getCost() {
        return 3500.0;
    }
}

//Base Decorator
abstract class ReservationDecorator implements RoomReservation{
    protected RoomReservation roomReservation;

    public ReservationDecorator(RoomReservation roomReservation){
        this.roomReservation=roomReservation;
    }

    @Override
    public String getDescription() {
        return roomReservation.getDescription();
    }

    @Override
    public double getCost() {
        return roomReservation.getCost();
    }
}

//Concrete Decorators
class BreakfastExtra extends ReservationDecorator{

    public BreakfastExtra(RoomReservation roomReservation){
        super(roomReservation);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + "+ Açık Büfe Kahvaltı";
    }

    @Override
    public double getCost() {
        return super.getCost() + 350.0;
    }
}

class SpaExtra extends ReservationDecorator{

    public SpaExtra(RoomReservation roomReservation){
        super(roomReservation);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + "+ Spa kullanımı";
    }

    @Override
    public double getCost() {
        return super.getCost() + 800.0;
    }
}

class TransferExtra extends ReservationDecorator{

    public TransferExtra(RoomReservation roomReservation){
        super(roomReservation);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + "+ VIP transfer";
    }

    @Override
    public double getCost() {
        return super.getCost() + 1200.0;
    }
}

