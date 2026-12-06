/*
 * Original Starter Code: Professor Darrell Payne, Bellevue University
 * Modified/Configured by: Eric Sengvanhpheng
 * Date: December 2026
 * Course: CSD 420 - Advanced Java Programming
 * Assignment: Module 9 - Database Setup & JDBC Test
 */
import java.sql.*;

/**
 * Connects to the local MySQL databasedb database and inserts data into the address33 table.
 */
public class InsertData{

  Connection con;

  Statement stmt;

  /**
   * Constructor for InsertData class.
   * Initializes the connection to the database and creates the statement object.
   */
  public InsertData(){

    try{
      // Load MySQL JDBC driver and connect to databasedb as student1 with password pass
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
      // Insert data into the address33 table
      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(55,'Larry','Rich','1111 Redwing Circle888','Bellevue','NE','68123')") + "row updated");

      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(1,'Fine','Ruth','1111 Redwing Circle','Bellevue','NE','68123')") + "row updated");
      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(2,'Howard','Curly','1000 Galvin Road South','Bellevue','NE','68005')") + "row updated");
      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(3,'Howard','Will','2919 Redwing Circle','Bellevue','NE','68123')") + "row updated");

      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(4,'Wilson','Larry','1121 Redwing Circle','Bellevue','NE','68124')") + "row updated");
      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(5,'Johnson','George','1300 Galvin Road South','Bellevue','NE','68006')") + "row updated");
      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(6,'Long','Matthew','2419 Redwing Circle','Bellevue','NE','68127')") + "row updated");

      System.out.println(
      stmt.executeUpdate("INSERT INTO address33 VALUES(44,'Tom','Matthew','1999 Redwing Circle','Bellevue','NE','68123')") + "row updated");

      // Commit the transaction
      stmt.executeUpdate("COMMIT");

      System.out.println("Data Inserted");
    }
    catch(SQLException e){
      // If the data insertion fails, print an error message
      System.out.println(e);
      System.out.println("Insert Data Failed");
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
   * Main method for InsertData class.
   * Instantiates InsertData to execute the data insertion.
   * 
   * @param args Command-line arguments (not used)
   */
  public static void main(String args[]) {

    InsertData InsertData = new InsertData();
  }
}