package uk.example.movies.auth;

import uk.example.movies.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Authenticator {
    private static boolean isLoggedIn;

    public Authenticator() {
        isLoggedIn = false;
    }

    public static boolean login(Scanner scanner, String email, String password) throws SQLException {
        /*IO.println("Please enter your email address.");
        String email = scanner.nextLine();
        IO.println("Please enter your password.");
        String password = scanner.nextLine();*/
        String sql = "SELECT * FROM Users WHERE email=? AND password=?";
        Connection conn = DatabaseConnection.getConnection();
        var stnt = conn.prepareStatement(sql);
        stnt.setObject(1, email);
        stnt.setObject(2, password);
        var rs = stnt.executeQuery();
        if (rs.next())
            isLoggedIn = true;
        return isLoggedIn;
    }

    public static void register(Scanner scanner) throws SQLException {
        IO.println("Please enter the email address you wish to sign up with.");
        String email = scanner.nextLine();
        IO.println("Please enter a password.");
        String password = scanner.nextLine();
        String sql = "INSERT INTO Users (email, password) VALUES (?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        var stnt = conn.prepareStatement(sql);
        stnt.setObject(1, email);
        stnt.setObject(2, password);
        int result = stnt.executeUpdate();
        if (result>0)
            IO.println("New user account created.");
        else
            IO.println("No new user account created.");
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }
}