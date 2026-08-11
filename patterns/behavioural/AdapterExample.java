import java.util.Map;

public class AdapterExample {
  void main() {
    Logger logger = new ExternalMetricsSDKAdapter(new ExternalMetricsSDK());
    logger.log("hehe");
  }
}

interface Logger {
  void log(String msg);
}

class SimpleLogger implements Logger {
  @Override
  public void log(String msg) {
    System.out.println("Using SimpleLogger " + msg);
  }
}

class ExternalMetricsSDK {
  void recordEvent(String eventName, Map<String, String> tags) {
    System.out.println("Using ExternalMetricsSDK " + eventName);
    System.out.println(tags);
  }
}

class ExternalMetricsSDKAdapter implements Logger {
  private ExternalMetricsSDK externalMetricsSDK;

  public ExternalMetricsSDKAdapter(ExternalMetricsSDK externalMetricsSDK) {
    this.externalMetricsSDK = externalMetricsSDK;
  }

  @Override
  public void log(String msg) {
    Map<String, String> tags = Map.of("CLASS", "ExternalMetricsSDKAdapter");
    System.out.println(msg);
    this.externalMetricsSDK.recordEvent("Log", tags);
  }
}
