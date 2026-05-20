package com.day2proj2phase1;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
            // Create 2 Users
        User user1 = new User(
                101,
                "Vishnu",
                "vishnu@gmail.com"
        );

        User user2 = new User(
                102,
                "Arun",
                "arun@gmail.com"
        );

        // Create 3 Tickets
        Ticket ticket1 = new Ticket(
                1,
                "Login Issue",
                "Unable to login into account",
                "Open",
                user1
        );

        Ticket ticket2 = new Ticket(
                2,
                "Payment Error",
                "Payment failed during checkout",
                "In Progress",
                user2
        );

        Ticket ticket3 = new Ticket(
                3,
                "Page Not Loading",
                "Dashboard page loading slowly",
                "Closed",
                user1
        );

        // Display Ticket Details
        ticket1.displayDetails();

        ticket2.displayDetails();

        ticket3.displayDetails();
    }
}
