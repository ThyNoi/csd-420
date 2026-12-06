/*
 * Original Starter Code: Professor Darrell Payne, Bellevue University
 * Modified/Configured by: Eric Sengvanhpheng
 * Date: December 2026
 * Course: CSD 420 - Advanced Java Programming
 * Assignment: Module 9 - Database Setup & JDBC Test
 */
import java.sql.*;

/**
 * Connects to the local MySQL databasedb database and creates the address33 table.
 * Drops any existing address33 table first to ensure a clean setup.
 */
public class CreateTable{

  Connection con;

  Statement stmt;

  /**
   * Constructor for CreateTable class.
   * Initializes the connection to the database and creates the statement object.
   */
  public CreateTable(){

    // Load MySQL JDBC driver and connect to databasedb as student1 with password pass
    try{

      Class.forName("com.mysql.cj.jdbc.Driver");

      String url = "jdbc:mysql://localhost:3306/databasedb?";

      con = DriverManager.getConnection(url + "user=student1&password=pass");

      stmt = con.createStatement();
    }
    catch(Exception e){

      System.out.println("Error connection to database.");
      System.exit(0);
    }

    try{
      // Drop the address33 table if it exists
      // If the table does not exist, this will throw a SQLException
      stmt.executeUpdate("DROP TABLE address33"); 
      System.out.println("Table address Dropped");
    }
    catch(SQLException e){

      System.out.println("Table address does not exist");
    }

    try{
      // Create the address33 table with the specified columns
      stmt.executeUpdate("CREATE TABLE address33(ID int PRIMARY KEY,LASTNAME varchar(40)," +
                         "FIRSTNAME varchar(40), STREET varchar(40), CITY varchar(40), STATE varchar(40)," +
                         "ZIP varchar(40))");
      System.out.println("Table address Created");
    }
    catch(SQLException e){
      // If the table creation fails, print an error message
      System.out.println("Table address Creation failed");
    }

    try{
      // Close the statement object
      stmt.close();
      // Close the connection to the database
      con.close();
      System.out.println("Database connections closed");
    }
    catch(SQLException e){
      // If the connection close fails, print an error message
      System.out.println("Connection close failed");
    }
  }

  /**
   * Main method for CreateTable class.
   * Instantiates CreateTable to execute the database setup.
   * 
   * @param args Command-line arguments (not used)
   */
  public static void main(String args[]) {
    // Create a new instance of the CreateTable class
    CreateTable createTable = new CreateTable();
  }
}