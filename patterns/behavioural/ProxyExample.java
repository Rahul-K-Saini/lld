import java.time.Instant;

public class ProxyExample {

  void main() {
    DatabaseConnection connection = new RealDatabaseConnectionProxy();
    try {
      connection.query("SELECT 1");
      connection.query("DROP 1");
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }

  }
}

interface DatabaseConnection {
  void query(String sql) throws Exception;
}

class RealDatabaseConnection implements DatabaseConnection {
  public RealDatabaseConnection() {
    creatConnection();
  }

  void creatConnection() {
    System.out.println("creating db connection");
  }

  @Override
  public void query(String sql) {
    System.out.println("Executing query " + sql);
  }
}

class RealDatabaseConnectionProxy implements DatabaseConnection {
  private RealDatabaseConnection databaseConnection;

  @Override
  public void query(String sql) throws Exception {
    System.out.println("LOG: query execute " + sql + " " + Instant.now());
    if (sql.contains("DROP")) {
      throw new Exception("Dont have access to execute this query");
    }
    if (databaseConnection == null) {
      this.databaseConnection = new RealDatabaseConnection();
    }
    this.databaseConnection.query(sql);
  }
}
