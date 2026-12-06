import java.util.*;

class User {

  private String id;
  private List<Order> orders;

  User(String id) {
    this.id = id;
  }

  public String getId() {
    return id;
  }

  public List<Order> getOrders() {
    return orders;
  }

  boolean addOrder(Order o) {
    if (orders == null) {
      orders = new ArrayList<>();
    }
    return orders.add(o);
  }
}

class FoodItem {

  public FoodItem(String name, double price, int quantity) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
  }

  public FoodItem() {
  }

  private String name;
  private double price;
  private int quantity;

  public String getName() {
    return name;
  }

  public double getPrice() {
    return price;
  }

  public int getQuantity() {
    return quantity;
  }

}

// ================= ORDER =================
/*
 * Association:
 * - Order HAS-A User
 * 
 * Aggregation:
 * - Order HAS-A List<FoodItem>
 * 
 * Also:
 * - implement total cost calculation
 */
class Order {

  private String id;
  private User user;
  private List<FoodItem> items;

  public Order(String id, User user, List<FoodItem> items) {
    this.id = id;
    this.user = user;
    this.items = items;
  }

  public String getId() {
    return id;
  }

  public User getUser() {
    return user;
  }

  public List<FoodItem> getItems() {
    return items;
  }

  public double getTotalCost() {

    double totalCost = 0.0;

    for (FoodItem foodItem : items) {
      totalCost += foodItem.getPrice() * foodItem.getQuantity();
    }

    return totalCost;
  }
}

class OrderService {

  int counter = 1;

  Order createOrder(User user, List<FoodItem> items) {
    Order order = new Order("ORD" + counter++, user, items);
    user.addOrder(order);
    return order;
  }
}

// ================= MAIN =================
public class Codechef {
  public static void main(String[] args) {

    User user = new User("U1");

    List<FoodItem> items = new ArrayList<>();

    items.add(new FoodItem("Pizza", 100, 2));
    items.add(new FoodItem("Burger", 50, 1));

    OrderService service = new OrderService();
    Order order = service.createOrder(user, items);

    System.out.println(order.getTotalCost());
  }
}
