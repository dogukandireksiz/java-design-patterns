public class Main {
    public static void main(String[] args) {

        HotelRoom standardTemplate = new HotelRoom("TDB","Kraliçe Yatak",true,"Şehir Manzarası");

        HotelRoom room101 =  standardTemplate.cloneRoom();
        room101.setRoomNumber("101");

        HotelRoom room102 =  standardTemplate.cloneRoom();
        room102.setRoomNumber("102");

        System.out.println(standardTemplate);
        System.out.println(room101);
        System.out.println(room102);

        Modification baseMod = new Modification("Titanyum Gri", "Standart Siyah");

        ConfiguredVehicle baseCar = new ConfiguredVehicle("1 Serisi",baseMod);

        ConfiguredVehicle projectCar = (ConfiguredVehicle) baseCar.cloneVehicle();

        projectCar.getMod().setPlasticPartsColor("Karbon fiber");

        System.out.println(baseCar);
        System.out.println(projectCar);
    }
}