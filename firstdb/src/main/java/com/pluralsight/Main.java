package com.pluralsight;


import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        String username = "root";
        String password = "yearup";
        String database = "northwind";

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

        String query = """
                SELECT
                
                CompanyName, ContactName, orders.orderid
                
                FROM northwind.customers
                left join orders on customers.CustomerID = orders.customerid
                order by ContactName;
                """;

        // 2. Execute your query
        ResultSet results = statement.executeQuery(query);

        // process the results
        while (results.next()) {
            String companyName = results.getString("CompanyName");
            String contactName = results.getString("ContactName");
            int orderId = results.getInt("orderid");

            System.out.printf("%-30s %-30s %20d\n", companyName, contactName, orderId);

           // System.out.println(companyName);
        }

        // 3. Close the connection
        connection.close();

    }
}