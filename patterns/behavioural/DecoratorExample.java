public class DecoratorExample {
  void main() {
    Notifier notifier = new Logging(new SMSForwarding(new MessageEncryption(new BasicNotification())));
    notifier.sendNotification();

  }
}

interface Notifier {
  void sendNotification();
}

class BasicNotification implements Notifier {
  @Override
  public void sendNotification() {
    System.out.println("Using basic notificaion");
  }
}

// this is the MVP here understand this
abstract class NotificationDecorator implements Notifier {
  protected final Notifier wrapped;

  protected NotificationDecorator(Notifier wrapped) {
    this.wrapped = wrapped;
  }

  @Override
  public void sendNotification() {
    wrapped.sendNotification();
  }
}

class SMSForwarding extends NotificationDecorator {

  public SMSForwarding(Notifier wrapped) {
    super(wrapped);
  }

  @Override
  public void sendNotification() {
    wrapped.sendNotification();
    System.out.println("SMS forwarding");
  }

}

class MessageEncryption extends NotificationDecorator {

  public MessageEncryption(Notifier wrapped) {
    super(wrapped);
  }

  @Override
  public void sendNotification() {
    System.out.println("Message Encryption");
    wrapped.sendNotification();
  }

}

class Logging extends NotificationDecorator {

  public Logging(Notifier wrapped) {
    super(wrapped);
  }

  @Override
  public void sendNotification() {
    wrapped.sendNotification();
    System.out.println("Logging Notifier");
  }

}
