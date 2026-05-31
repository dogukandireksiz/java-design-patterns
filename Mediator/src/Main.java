public class Main {
    public static void main(String[] args) {

        InjoyStaffMediator injoyStaffMediator = new InjoyStaffMediator();

        Receptionist receptionist = new Receptionist(injoyStaffMediator,"ALi");
        Housekeeper housekeeper = new Housekeeper(injoyStaffMediator,"Ayşe");
        injoyStaffMediator.addStaff(receptionist);
        injoyStaffMediator.addStaff(housekeeper);
        receptionist.send("Oda 101'den çıkış yapıldı, temizlik gerekiyor.");

        InnjoyRoomMediator innjoyRoomMediator = new InnjoyRoomMediator();
        Window window = new Window(innjoyRoomMediator,"Window");
        AirConditioner airConditioner = new AirConditioner(innjoyRoomMediator,"AC");
        SmartSensor smartSensor = new SmartSensor(innjoyRoomMediator,"Sensor");
        innjoyRoomMediator.setWindow(window);
        innjoyRoomMediator.setAc(airConditioner);
        smartSensor.detectMotion();
        window.open();
        smartSensor.detectMotion();
        window.close();
        smartSensor.detectMotion();
    }
}