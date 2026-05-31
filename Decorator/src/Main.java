public class Main {
    public static void main(String[] args) {
//        String rezervasyonMesaji = "Oda 104 için rezervasyonunuz onaylanmıştır.";
//
//        System.out.println("Sadece Email");
//        Notifier sadeceEmail = new EmailNotifier();
//        sadeceEmail.send(rezervasyonMesaji);
//
//        System.out.println("Email + Sms");
//        Notifier emailveSms = new SmsNotifierDecorator(new EmailNotifier());
//        emailveSms.send(rezervasyonMesaji);
//
//        System.out.println("Email + SMS + Slack");
//        Notifier emailSmsSlack = new SlackNotifierDecorator(
//                new SmsNotifierDecorator(
//                        new EmailNotifier()
//                )
//        );
//        emailSmsSlack.send(rezervasyonMesaji);
//
//        System.out.println("Suit Oda");
//        RoomReservation suit = new SuiteRoom();
//        System.out.println(suit.getDescription());
//        System.out.println(suit.getCost());
//
//        System.out.println("Standart Oda");
//        RoomReservation standart = new StandardRoom();
//        System.out.println(standart.getDescription());
//        System.out.println(standart.getCost());
//
//        System.out.println("Standart oda kahvaltı ve spa extralı");
//        RoomReservation standart1 = new BreakfastExtra(new SpaExtra(new StandardRoom()));
//        System.out.println(standart1.getDescription());
//        System.out.println(standart1.getCost());
//
//        System.out.println("Suit oda tüm ekstralı");
//        RoomReservation fullSuit = new SpaExtra(new BreakfastExtra(new TransferExtra(new SuiteRoom())));
//        System.out.println(fullSuit.getDescription());
//        System.out.println(fullSuit.getCost());

        String data = "Musteri: Dogukan, Kart No: 4545 1234 5678 9999";
        DataProcessor dataProcessor = new MakingDecorator(new RawDataprocessor());
        System.out.println(dataProcessor.process(data));

        DataProcessor dataProcessor1 = new MakingDecorator(new Base64Decorator(new PrefixDecorator(new RawDataprocessor())));
        System.out.println(dataProcessor1.process(data));
    }
}