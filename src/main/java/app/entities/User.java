package app.entities;

public class User {

    private int userId;
    private String userName;
    private String passweord;
    private String role;

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", passweord='" + passweord + '\'' +
                ", role='" + role + '\'' +
                '}';
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassweord() {
        return passweord;
    }

    public String getRole() {
        return role;
    }

    public User(int userId, String userName, String passweord, String role) {
        this.userId = userId;
        this.userName = userName;
        this.passweord = passweord;
        this.role = role;



    }
}
