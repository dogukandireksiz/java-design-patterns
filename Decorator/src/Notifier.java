//Component Interface
public interface Notifier {
    void send(String message);
}

//Concrete Componenet
class EmailNotifier implements Notifier{
    @Override
    public void send(String message) {
        System.out.println("[Email Gönderildi] Mesaj:" + message);
    }
}

//Base Decorator
abstract class NotifierDecorator implements Notifier{
    protected Notifier notifier;

    public NotifierDecorator(Notifier notifier){
        this.notifier = notifier;
    }

    @Override
    public void send(String message) {
        notifier.send(message);
    }
}

//Concrete Decorators
class SmsNotifierDecorator extends NotifierDecorator{

    public SmsNotifierDecorator(Notifier notifier){
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("[SMS Gönderildi] Mesaj: " + message);
    }
}

class SlackNotifierDecorator extends NotifierDecorator{

    public SlackNotifierDecorator(Notifier notifier){
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("[Slack Gönderildi] Mesaj: " + message);
    }
}

