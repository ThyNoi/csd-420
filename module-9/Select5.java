/*
 * Original Starter Code: Professor Darrell Payne, Bellevue University
 * Modified/Configured by: Eric Sengvanhpheng
 * Date: December 2026
 * Course: CSD 420 - Advanced Java Programming
 * Assignment: Module 9 - Database Setup & JDBC Test
 */
import java.sql.*;

/**
 * Connects to the local MySQL databasedb database and selects data from the address33 table.
 */
public class Select5{

  /**
   * Main method for Select5 class.
   * Connects to databasedb and prints all records from the address33 table.
   * 
   * @param args Command-line arguments (not used)
   */
  public static void main(String args[]){

    try{
      // Load MySQL JDBC driver and connect to databasedb as student1 with password pass
      Connection con;

      Class.forName("com.mysql.cj.jdbc.Driver");

      String url = "jdbc:mysql://localhost:3306/databasedb?";
      // Create a connection to the database
      con = DriverManager.getConnection(url + "user=student1&password=pass");

      System.out.println("Connection established - now executing a select");
      // Create a statement object
      Statement stmt = con.createStatement();
      // Execute the query
      ResultSet rs = stmt.executeQuery("SELECT * FROM address33");

     System.out.println("Received Results:");
     // Get the number of columns in the result set
     int i = rs.getMetaData().getColumnCount();
     // Iterate through the results
     while(rs.next()){

       for(int x = 1; x <= i; ++x){
         // Print the result
         System.out.println(rs.getString(x));
       }

       System.out.println("");
     }

     // Close the statement object
     stmt.close();
     // Close the connection to the database
     con.close();
    }
    catch (java.lang.Exception ex){
      // If the exception occurs, print the stack trace
      ex.printStackTrace();
    }
  }
}