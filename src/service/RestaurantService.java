package service;

import model.MenuItem;
import model.Restaurant;
import util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class RestaurantService {

    public void loadRestaurants(){
        List<MenuItem> menu1=new ArrayList<>();
        menu1.add(new MenuItem("ITEM-1","Burger",120,true));
        menu1.add(new MenuItem("ITEM-2","Pizza",250,true));

        Restaurant r1=new Restaurant("RES-1","Haldiram",menu1);

        List<MenuItem> menu2=new ArrayList<>();
        menu2.add(new MenuItem("ITEM-3", "Biryani",180,true));
        menu2.add(new MenuItem("ITEM-4","Roll",90,false));

        Restaurant r2=new Restaurant("RES-2","Bikaner", menu2);

        DataStore.restaurants.add(r1);
        DataStore.restaurants.add(r2);

    }

    public void showMenu(){
        for (Restaurant r: DataStore.restaurants){
            System.out.println("\nRestaurant: "+r.getName());
            for (MenuItem item: r.getMenuItems()){
                System.out.println(
                        item.getItemId()+" | "+
                        item.getItemName()+" | ₹" +
                        item.getPrice()+" | Available: " +
                        item.isAvailable()
                );
            }
        }
    }


}
