package com.day2proj2phase1;
public class Ticket{
   
    // Private Fields
    private int ticketId;
    private String title;
    private String description;
    private String status;

    // Reference to User
    private User user;

    // Parameterized Constructor
    public Ticket(int ticketId,
                  String title,
                  String description,
                  String status,
                  User user) {

        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.user = user;
    }

    // Public Getters
    public int getTicketId() {
        return ticketId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public User getUser() {
        return user;
    }

    // Display Method
    public void displayDetails() {

        System.out.println("Ticket ID : " + ticketId);
        System.out.println("Title : " + title);
        System.out.println("Description : " + description);
        System.out.println("Status : " + status);

        System.out.println("\nAssigned User Details:");
        user.displayDetails();

        System.out.println("--------------------------------");
    }
}