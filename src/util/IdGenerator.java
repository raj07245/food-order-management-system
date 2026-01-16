package util;

public class IdGenerator {
    private static int userCount=100;
    private static int orderCount=500;

    public static String generateUserId(){
        return "USER-" + (++userCount);
    }

    public static String generateOrderId(){
        return "ORDER-"+ (++orderCount);
    }
}
