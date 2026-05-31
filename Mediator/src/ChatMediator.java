import java.util.ArrayList;
import java.util.List;

//Mediator Interface
public interface ChatMediator {

    void SendMessage(String message, Staff sender);
    void addStaff(Staff staff);
}

abstract class Staff{
    protected ChatMediator mediator;
    protected String name;

    public Staff(ChatMediator mediator,String name){
        this.mediator = mediator;
        this.name = name;
    }

    public abstract void send(String message);
    public abstract void receive(String message);

}

class InjoyStaffMediator implements ChatMediator{
    List<Staff> staffList;
    public InjoyStaffMediator(){
        this.staffList = new ArrayList<>();
    }

    @Override
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    @Override
    public void SendMessage(String message, Staff sender) {
        for(Staff staff : staffList){
            if(staff != sender){
                staff.receive(message);
            }
        }
    }
}

class Receptionist extends Staff{
    public Receptionist(ChatMediator mediator,String name){
        super(mediator,name);
    }

    @Override
    public void send(String message) {
        System.out.println(this.name + " gönderiyor: " + message);
        this.mediator.SendMessage(message,this);
    }

    @Override
    public void receive(String message) {
        System.out.println(this.name + " mesaji aldi: " + message);
    }
}

class Housekeeper extends Staff{
    public Housekeeper(ChatMediator mediator,String name){
        super(mediator,name);
    }

    @Override
    public void send(String message) {
        System.out.println(this.name + " gönderiyor: " + message);
        this.mediator.SendMessage(message,this);

    }

    @Override
    public void receive(String message) {
        System.out.println(this.name + " mesaji aldı: " + message);
    }
}