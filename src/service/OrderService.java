package service;

import exception.OrderException;
import model.MenuItem;
import model.Order;
import model.Restaurant;
import model.User;
import util.DataStore;
import util.IdGenerator;

public class OrderService {
    public Order placeOrder(String userId,String itemId,int quantity){
        if(quantity <=0){
            throw new OrderException("Quantity must be greater than zero");
        }

        User user=null;
        for (User u: DataStore.users){
            if (u.getUserId().equals(userId)){
                user=u;
                break;
            }
        }
        if (user==null){
            throw new OrderException("User not found");
        }

        MenuItem selectedItem=null;
        for (Restaurant r: DataStore.restaurants){
            for (MenuItem item : r.getMenuItems()){
                if (item.getItemId().equals(itemId)){
                    selectedItem=item;
                    break;
                }
            }
        }
        if (selectedItem==null){
            throw new OrderException("Item not found");
        }
        if (!selectedItem.isAvailable()){
            throw new OrderException("Item is currently unavailable");
        }

        double total= selectedItem.getPrice()*quantity;

        Order order= new Order(
                IdGenerator.generateOrderId(),
                user,
                selectedItem,
                quantity,
                total,
                "PLACED"
        );

        DataStore.orders.add(order);
        return order;
    }

}
