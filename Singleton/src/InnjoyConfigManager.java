//Singleton class
public class InnjoyConfigManager {
    private static InnjoyConfigManager instance;
    private String dbUrl = "jdbc:postgresql://localhost:5432/innjoy_db";

    private InnjoyConfigManager(){}

    public static InnjoyConfigManager getInstance(){
        if(instance == null){

            instance = new InnjoyConfigManager();
        }
        return instance;
    }

    public String getDbUrl() {
        return dbUrl;
    }


}

