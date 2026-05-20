package com.day2proj2phase1;
public class User {
 private int userId;
    private String userName;
    private String email;

    // Parameterized Constructor
    public User(int userId, String userName, String email) {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
    }

    // Public Getters
    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    // Display Method
    public void displayDetails() {

        System.out.println("User ID : " + userId);
        System.out.println("User Name : " + userName);
        System.out.println("Email : " + email);
    }
    
}
