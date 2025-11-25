package com.pluralsight;

import java.sql.*;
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

            for(Film f : myFilms){
                System.out.println(f);
            }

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

        // load the MySQL Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        String query = "SELECT film_id, title, release_year, length FROM film;";

        try(Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(query);
            )
        {

            while (result.next()) {
                int filmId = result.getInt("film_id");
                String title = result.getString("title");
                int year = result.getInt("release_year");
                int length = result.getInt("length");
                Film f = new Film(filmId, title, year, length);
                films.add(f);
            }

        }

        return films;
    }

}