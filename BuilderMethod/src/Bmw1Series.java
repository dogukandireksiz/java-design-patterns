// 3. Product: Üretilecek Karmaşık Nesne
public class Bmw1Series {
    private String mirrors;
    private String wheels;
    private String suspension;

    public void setMirrors(String mirrors){ this.mirrors = mirrors};
    public void setWheels(String wheels){this.wheels = wheels};
    public void setSuspension(String suspension){this.suspension = suspension};

    public void showSpecs(){
        System.out.println("Araç Özellikleri: " + mirrors + "," + wheels + "," + suspension);
    }
}

// 1. Builder Interface: Ortak Adımlar
interface CarBuilder{
    void reset();
    void buildMirrors();
    void buildWheels();
    void buildSuspension();
}

// 2. Concrete Builder: Spesifik bir konfigürasyonu uygulayan inşacı

class CustomProjectBuilder implements CarBuilder{

    private Bmw1Series car;

    public CustomProjectBuilder(){this.reset();}


    @Override
    public void reset() {
        this.car = new Bmw1Series();
    }

    @Override
    public void buildMirrors() {
        this.car.setMirrors("Titanyum Gri Aynalar");
    }

    @Override
    public void buildWheels() {
        this.car.setWheels("Özel Üretim Alaşım Jantlar");
    }

    @Override
    public void buildSuspension() {
        this.car.setSuspension("Alçaltılmış Spor Süspansiyon");
    }

    public Bmw1Series getCar() {
        return this.car;
    }
}

// 4. Director: Adımların sırasını yöneten sınıf

class ModificationDirector{
    public void makeTrackDayCar(CarBuilder builder){
        builder.reset();
        builder.buildSuspension();
        builder.buildWheels();
        builder.buildMirrors();
    }
}

class Main{
    public static void main(String[] args){
        ModificationDirector director = new ModificationDirector();
        CustomProjectBuilder builder = new CustomProjectBuilder();

        director.makeTrackDayCar(builder);
        Bmw1Series myCar = builder.getCar();
        myCar.showSpecs();
    }
}