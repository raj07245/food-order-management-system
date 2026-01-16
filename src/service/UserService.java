package service;

import exception.OrderException;
import model.User;
import util.DataStore;
import util.IdGenerator;

public class UserService {
    public User registerUser(String name,String mobile,String address){
        for (User user: DataStore.users){
            if (user.getMobile().equals(mobile)){
                throw new OrderException("User already exists with this mobile number ");
            }
        }
        String userId= IdGenerator.generateUserId();
        User user=new User(userId,name,mobile,address);

        DataStore.users.add(user);
        return user;
    }

}
