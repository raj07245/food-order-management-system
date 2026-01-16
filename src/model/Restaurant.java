package model;

import java.util.List;

public class Restaurant {
    private String restaurantId;
    private String name;
    private List<MenuItem> menuItems;

    public Restaurant(String restaurantId, String name, List<MenuItem> menuItems) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.menuItems = menuItems;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public String getName() {
        return name;
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }
}

