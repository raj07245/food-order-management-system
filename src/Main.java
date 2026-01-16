
import exception.OrderException;
import model.Order;
import model.User;
import service.OrderService;
import service.RestaurantService;
import service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UserService userService= new UserService();
        RestaurantService restaurantService= new RestaurantService();
        OrderService orderService=new OrderService();

        restaurantService.loadRestaurants();

        try{
            System.out.println("=== Users Registration ===");
            System.out.println("Name: ");
            String name = sc.nextLine();
            System.out.println("Mobile: ");
            String mobile= sc.nextLine();
            System.out.println("Address: ");
            String address= sc.nextLine();

            User user= userService.registerUser(name,mobile,address);
            System.out.println("User Registered with Id: "+user.getUserId());

            System.out.println("\n=== MENU ===");
            restaurantService.showMenu();

            System.out.println("\nEnter Item Id to order: ");
            String itemId=sc.nextLine();
            System.out.println("Enter Quantity: ");
            int qty=sc.nextInt();

            Order order= orderService.placeOrder(user.getUserId(),itemId,qty);

            System.out.println("\n=== Order Success===");
            System.out.println("Order Id: "+order.getOrderId());
            System.out.println("Total Amount: ₹ "+ order.getTotalAmount());
            System.out.println("Status: "+order.getStatus());

        }catch (OrderException e){
            System.out.println("ERROR: "+ e.getMessage());
        }

    }
}
