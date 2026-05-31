//Target Interface
public interface ModernSIEM {
    void pushLog(String level, String message, String sourceIP);
}

//Adaptee
class LegacyFirewall{
    void sendAlert(short severityCode, String rawData){
        System.out.println("[LEGACY FIREWALL ALERT] Derece: " + severityCode + "-> Veri: " + rawData);
    }

}


//Adapter
class FirewallAdapter implements ModernSIEM{
    LegacyFirewall legacyFirewall;
    public FirewallAdapter(LegacyFirewall legacyFirewall){
        this.legacyFirewall = legacyFirewall;
    }

    @Override
    public void pushLog(String level, String message, String sourceIP) {
        short level1;
        if (level.equals("WARNING")) {
            level1 = 2;
        } else if (level.equals("ERROR")) {
            level1 = 3;
        }else{
            level1 = 1;
        }
        String newMessageIp = sourceIP + "|" + message;
        legacyFirewall.sendAlert(level1,newMessageIp);
    }
}
