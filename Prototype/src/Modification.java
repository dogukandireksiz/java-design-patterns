public class Modification {
    String mirrorColor;
    String plasticPartsColor;

    public Modification(String mirrorColor, String plasticPartsColor) {
        this.mirrorColor = mirrorColor;
        this.plasticPartsColor = plasticPartsColor;
    }

    public String getMirrorColor() {
        return mirrorColor;
    }

    public void setMirrorColor(String mirrorColor) {
        this.mirrorColor = mirrorColor;
    }

    public String getPlasticPartsColor() {
        return plasticPartsColor;
    }

    public void setPlasticPartsColor(String plasticPartsColor) {
        this.plasticPartsColor = plasticPartsColor;
    }

    @Override
    public String toString() {
        return "Modification{" +
                "mirrorColor='" + mirrorColor + '\'' +
                ", plasticPartsColor='" + plasticPartsColor + '\'' +
                '}';
    }

}

interface VehiclePrototype{
    VehiclePrototype cloneVehicle();
}

class ConfiguredVehicle implements VehiclePrototype{
    String modelName;
    Modification mod;

    public ConfiguredVehicle(String modelName, Modification mod) {
        this.modelName = modelName;
        this.mod = mod;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Modification getMod() {
        return mod;
    }

    public void setMod(Modification mod) {
        this.mod = mod;
    }

    @Override
    public String toString() {
        return "ConfiguredVehicle{" +
                "modelName='" + modelName + '\'' +
                ", mod=" + mod +
                '}';
    }

    @Override
    public VehiclePrototype cloneVehicle() {
        return new ConfiguredVehicle(this.modelName,new Modification(this.mod.mirrorColor,this.mod.plasticPartsColor));
    }
}

