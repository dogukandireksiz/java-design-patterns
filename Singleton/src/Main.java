public class Main {
    public static void main(String[] args) {
        InnjoyConfigManager config1 = InnjoyConfigManager.getInstance();
        InnjoyConfigManager config2 = InnjoyConfigManager.getInstance();
        System.out.println(config2 == config1);

        System.out.println("Sistem Başlatılıyor");
        //Thread 1: Birinci kullanıcı log atıyor
        Thread thread1 = new Thread(() -> {
            InnjoyAuditLogger logger = InnjoyAuditLogger.getInstance();
            logger.log("Kullanici 1 ödeme yapti.");
        });

        //Thread 2: ikinci kullanıcı aynı anda log atıyor
        Thread thread2 = new Thread(() -> {
            InnjoyAuditLogger logger = InnjoyAuditLogger.getInstance();
            logger.log("Kullanici 2 rezervasyon iptal etti.");
        });

        thread1.start();
        thread2.start();
    }
}