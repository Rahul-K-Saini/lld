public class DecoratorExample {
  void main(){
    Notifier notifier = new BasicNotification(new SMSForwarding( new BasicNotification() );
      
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

abstract class

class SMSForwarding extends BasicNotification {

  public SMSForwarding(Notifier wrapped) {
    super(wrapped);
  }

  @Override
  public void sendNotification() {
    wrapped.sendNotification();
    System.out.println("SMS forwarding");
  }

}

class MessageEncryption extends BasicNotification {

  public MessageEncryption(Notifier wrapped) {
    super(wrapped);
  }

  @Override
  public void sendNotification() {
    wrapped.sendNotification();
    System.out.println("Message Encryption");
  }

}

class Logging extends BasicNotification {

  public Logging(Notifier wrapped) {
    super(wrapped);
  }

  @Override
  public void sendNotification() {
    wrapped.sendNotification();
    System.out.println("Logging Notifier");
  }

}
