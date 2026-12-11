import java.sql.*;

/*
 * Eric Sengvanhpheng
 * CSD 420 - Module 10 Programming Assignment
 * December 2026
 * Purpose: JDBC database helper handling SELECT and UPDATE queries for the fans table.
 */

public class FanDB {
    private static final String URL = "jdbc:mysql://localhost:3306/databasedb";
    private static final String USER = "student1";
    private static final String PASS = "pass";

    /**
     * Queries the fans table by primary key ID and returns a populated Fan object,
     * or NULL if nop matching record is found.
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Grab one fan by ID (returns null if not found)
    public Fan getFan(int id) {
        String sql = "SELECT ID, firstname, lastname, favoriteteam FROM fans WHERE ID = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            // Move cursor to first row if record exists
            if (rs.next()) {
                return new Fan(
                    rs.getInt("ID"),
                    rs.getString("firstname"),
                    rs.getString("lastname"),
                    rs.getString("favoriteteam")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching fan: " + e.getMessage());
        }
        return null;
    }

    /**
     * Updates firstname, lastname, and favoriteteam in MySQL for the given Fans ID.
     * Returns true if a row was updated, false otherwise.
     */
    // Save edits back to MySQL (returns true if a row was actually updated)
    public boolean updateFan(Fan fan) {
        String sql = "UPDATE fans SET firstname = ?, lastname = ?, favoriteteam = ? WHERE ID = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) { 

            // Bind updated Fan fields to SQL placeholders
            ps.setString(1, fan.getFirstName());
            ps.setString(2, fan.getLastName());
            ps.setString(3, fan.getFavoriteTeam());
            ps.setInt(4, fan.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating fan: " + e.getMessage());
            return false;
        }
    }
}