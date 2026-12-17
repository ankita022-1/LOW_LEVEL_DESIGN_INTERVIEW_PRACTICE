package LLD.FoodOrder;

import java.util.*;

enum OrderStatus {
    PLACED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
}

class User {
    private String userId;
    private String name;
    private String address;

    public User(String userId, String name, String address) {
        this.userId = userId;
        this.name = name;
        this.address = address;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}

class MenuItem {
    private String itemId;
    private String name;
    private String description;
    private double price;
    private boolean isAvailable;

    public MenuItem(String itemId, String name, String description, double price) {
        this.itemId = itemId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.isAvailable = true;
    }

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}

class Restaurant {
    private String restaurantId;
    private String name;
    private String location;
    private List<MenuItem> menu;

    public Restaurant(String restaurantId, String name, String location) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.location = location;
        this.menu = new ArrayList<>();
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public String getName() { return name; }
}

class OrderItem {
    private MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public double getPrice() {
        return menuItem.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return quantity + " x " + menuItem.getName() + " ($" + getPrice() + ")";
    }
}

class Order {
    private String orderId;
    private User user;
    private Restaurant restaurant;
    private List<OrderItem> items;
    private OrderStatus status;
    private double totalAmount;

    public Order(String orderId, User user, Restaurant restaurant, List<OrderItem> items) {
        this.orderId = orderId;
        this.user = user;
        this.restaurant = restaurant;
        this.items = items;
        this.status = OrderStatus.PLACED;
        this.totalAmount = calculateTotal();
    }

    private double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    String getOrderId() { return orderId; }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("Order " + orderId + " status updated to " + newStatus);
    }

    public void printOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("User: " + user.getName());
        System.out.println("Restaurant: " + restaurant.getName());
        System.out.println("Items:");
        for (OrderItem item : items) {
            System.out.println("  " + item);
        }
        System.out.println("Total amount: $" + totalAmount);
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}
