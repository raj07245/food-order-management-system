package model;

public class User {
    private String userId;
    private String name;
    private String mobile;
    private String address;

    public User(String userId, String name, String mobile, String address) {
        this.userId = userId;
        this.name = name;
        this.mobile = mobile;
        this.address = address;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getMobile() {
        return mobile;
    }

    public String getAddress() {
        return address;
    }
}
