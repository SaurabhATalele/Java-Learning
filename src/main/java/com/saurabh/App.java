package com.saurabh;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Configuration config = new Configuration(); // Initialize the configiuration for session
        config.configure(); // get the Configuration file and set the configuration for session

        SessionFactory factory = config.buildSessionFactory(); // Build the session factory

        Session session = factory.openSession(); // Open the session

        Transaction transaction = session.beginTransaction(); // Begin the transaction

        Users user = new Users(0, "Saurabh", "saurabh@email.com"); // create user object

        session.persist(user); // Save the user object

        transaction.commit(); // complete the transaction

        System.out.println("User created successfully"); // print the success message

        session.close(); // close the session
        factory.close(); // close the session factory

    }
}