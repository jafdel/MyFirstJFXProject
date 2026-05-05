package org.javafx.myfirstjfxproject;

import javafx.application.Application;

import java.sql.SQLException;

public class Launcher {
    public static void main(String[] args) throws SQLException {
        Application.launch(HelloApplication.class, args);
    }
}
