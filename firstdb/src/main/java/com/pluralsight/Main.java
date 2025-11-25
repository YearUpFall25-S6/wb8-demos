package com.pluralsight;


import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        String username = "root";
        String password = "yearup";
        String database = "world";

        String databaseurl = "jdbc:mysql://localhost:3306/" + database;

        System.out.println("Hello world!");

        // load the MySQL Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 1. open a connection to the database
        // use the database URL to point to the correct database
        Connection connection;
        connection = DriverManager.getConnection(
                databaseurl,
                username,
                password);

        // create statement
        // the statement is tied to the open connection
        Statement statement = connection.createStatement();
        // define your query
//        String query = "SELECT Name FROM city " +
//                "WHERE CountryCode = 'USA'";

       String countryCode =  ConsoleHelper.promptForString("Enter the country");

       // String countryCode = "ARG";

        String query = " SELECT Name FROM city where countrycode = '" + countryCode + "'";

        // 2. Execute your query
        ResultSet results = statement.executeQuery(query);

        // process the results
        while (results.next()) {
            String city = results.getString("Name");

            System.out.println(city);

           // System.out.println(companyName);
        }

        // 3. Close the connection
        results.close();
        statement.close();
        connection.close();

    }
}