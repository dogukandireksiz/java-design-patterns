public class Main {
    public static void main(String[] args) {
        LocalPayment yerel = new BankalarArasiOdeme();
        yerel.pay(700.0);
        GlobalStripeService stripe = new GlobalStripeService();
        LocalPayment yerel2 = new StripeAdapter(stripe);
        yerel2.pay(700.0);

        LegacyFirewall oldFirewall = new LegacyFirewall();
        ModernSIEM siemLogger = new FirewallAdapter(oldFirewall);
        siemLogger.pushLog("INFO", "Sistem baslatildi", "127.0.0.1");
        siemLogger.pushLog("WARNING", "Nmap port taramasi algilandi", "192.168.1.50");
        siemLogger.pushLog("ERROR", "SQL Injection saldirisi engellendi", "10.0.0.5");
    }
}