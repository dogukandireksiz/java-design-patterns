//Singleton Class
public class InnjoyAuditLogger {
    private static volatile InnjoyAuditLogger instance;

    private InnjoyAuditLogger(){}

    private int logCount = 0;

    public static InnjoyAuditLogger getInstance(){
        if(instance == null){
            synchronized (InnjoyAuditLogger.class){
                if(instance == null){
                    instance = new InnjoyAuditLogger();
                }
            }
        }
        return instance;

    }

    public void log(String message){
        logCount++;
        System.out.println("[LOG " + logCount + "] " + message);
    }

}
