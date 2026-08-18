public class Proxy {
  void main() {
    Image image = new ImageProxy("rahul");
    System.out.println("here something happened");
    image.display();
  }
}

// Virtual Proxy
interface Image {
  void display();
}

class RealImage implements Image {

  private String filename;

  RealImage(String filename) {
    this.filename = filename;
    loadFromDisk(); // expensive!
  }

  private void loadFromDisk() {
    System.out.println("Loading " + filename + " from disk");
  }

  public void display() {
    System.out.println("Displaying " + filename);
  }
}

class ImageProxy implements Image {
  private final String filename;
  private RealImage realImage; // NOT created yet

  ImageProxy(String filename) {
    this.filename = filename;
  }

  public void display() {
    if (realImage == null) {
      realImage = new RealImage(filename); // only pay the expensive cost when ACTUALLY needed
    }
    realImage.display();

  }
}

// 2. Protection Proxy — access control

// class SecuredDocument implements Document {
// private final Document realDocument;
// private final User currentUser;
//
// public void view() {
// if (!currentUser.hasPermission("READ")) {
// throw new SecurityException("Access denied");
// }
// realDocument.view();
// }
// }

// 3. Caching Proxy
// class CachingWeatherService implements WeatherService {
// private final WeatherService realService;
// private final Map<String, WeatherData> cache = new HashMap<>();
//
// public WeatherData getWeather(String city) {
// return cache.computeIfAbsent(city, realService::getWeather); // only calls
// real service on cache miss
// }
// }
