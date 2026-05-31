import java.lang.reflect.Member;

//Mediator Interface
public interface RoomMediator {
    void notify(SmartDevice sender,String event);
}

//Colleague Abstract Class
abstract class SmartDevice {
    protected RoomMediator mediator;
    protected String name;
    public SmartDevice(RoomMediator mediator,String name){
        this.mediator = mediator;
        this.name = name;
    }
}

//Concrete Colleagues
class Window extends SmartDevice{
    boolean isOpen = false;

    public Window(RoomMediator mediator,String name){
        super(mediator,name);
    }

    void open(){
        isOpen = true;
        mediator.notify(this,"OPENED");
    }

    void close(){
        isOpen = false;
        mediator.notify(this,"CLOSED");
    }

    boolean isWindowOpen(){
        return  isOpen;
    }
}

class AirConditioner extends SmartDevice{

    public AirConditioner(RoomMediator mediator,String name){
        super(mediator,name);
    }

    void turnOn(){
        System.out.println("Klima Açıldı.");
    }

    void turnOff(){
        System.out.println("Klima Kapatıldı.");
    }
}

class SmartSensor extends SmartDevice{

    public SmartSensor(RoomMediator mediator,String name){
        super(mediator,name);
    }

    void detectMotion(){
        System.out.println("Sensör: Hareket algılandı!");
        mediator.notify(this,"MOTION");
    }

    void clearMotion(){
        System.out.println("Sensör: Odada kimse yok.");
        mediator.notify(this,"NO_MOTION");
    }

}

//Concrete Mediator
class InnjoyRoomMediator implements RoomMediator{
    private Window window;
    private AirConditioner ac;

    public void setWindow(Window window) {
        this.window = window;
    }

    public void setAc(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void notify(SmartDevice sender, String event) {
        if(event.equals("MOTION")){
            if(!window.isWindowOpen()){
                ac.turnOn();
            }
        }else if (event.equals("NO_MOTION")){
            ac.turnOff();
        }
        else if(event.equals("OPENED")){
            ac.turnOff();
        }
    }
}