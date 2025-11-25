package com.pluralsight;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static String username = "root";
    private static String password = "yearup";
    private static String database = "sakila";
    private static String url = "jdbc:mysql://localhost:3306/" + database;


    public static void main(String[] args)  {

        System.out.println("Welcome!");

        try{
            List<Film> myFilms = getFilms();
        }
        catch (ClassNotFoundException e) {
            System.out.println("There was a problem loading the driver: " + e.getMessage());
        }
        catch(SQLException e){
            System.out.println("There was a problem with the database: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("There was a general error:" + e.getMessage());
        }

        System.out.println("Goodbye!");

    }



    public static List<Film> getFilms() throws SQLException, ClassNotFoundException {

        ArrayList<Film> films = new ArrayList<>();

        Connection connection = null;

        try{
            // load the MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 1. open a connection to the database
            // use the database URL to point to the correct database

            connection = DriverManager.getConnection(
                    url,
                    username,
                    password);

            System.out.println("The connection is open!");

            //do something with the connection
            System.out.println("using the connection...");
            System.out.println("...");

            boolean someVar = true;
            if(someVar){
                throw new RuntimeException("Something bad just happened!");
            }



        }
        finally {
            if(connection != null){
                connection.close();
            }

            System.out.println("The connection is closed!");
        }



        return null;
    }

}