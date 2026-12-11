/*
 * Eric Sengvanhpheng
 * CSD 420 - Module 10 Programming Assignment
 * December 2026
 * Purpose: Swing GUI and JDBC application to view and update fan records in MySQL.
 */

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SengvanhphengStoreData {

    // Database connection constants
    private static final String URL = "jdbc:mysql://localhost:3306/databasedb";
    private static final String USER = "student1";
    private static final String PASS = "pass";

    // GUI input fields
    private JTextField idField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField teamField;

    /**
     * Entry point required by assignment: calls storeData() to launch the GUI.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SengvanhphengStoreData().storeData();
        });
    }

    /**
     * Builds and displays the Swing interface to view and update fan records.
     */
    public void storeData() {
        JFrame frame = new JFrame("Fan Database Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 260);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Form panel for ID, First Name, Last Name, and Favorite Team
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        formPanel.add(new JLabel("Fan ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("First Name:"));
        firstNameField = new JTextField();
        formPanel.add(firstNameField);

        formPanel.add(new JLabel("Last Name:"));
        lastNameField = new JTextField();
        formPanel.add(lastNameField);

        formPanel.add(new JLabel("Favorite Team:"));
        teamField = new JTextField();
        formPanel.add(teamField);

        // Button panel for Display and Update actions
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton displayButton = new JButton("Display");
        JButton updateButton = new JButton("Update");
        buttonPanel.add(displayButton);
        buttonPanel.add(updateButton);

        // Display button action: fetch fan by ID and populate fields
        displayButton.addActionListener(e -> handleDisplay(frame));

        // Update button action: save edited fields back to MySQL
        updateButton.addActionListener(e -> handleUpdate(frame));

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    /**
     * Reads the entered ID, fetches the matching Fan record, and populates the form.
     */
    private void handleDisplay(JFrame parent) {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "Please enter a Fan ID.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            Fan fan = getFan(id);

            if (fan != null) {
                firstNameField.setText(fan.getFirstName());
                lastNameField.setText(fan.getLastName());
                teamField.setText(fan.getFavoriteTeam());
            } else {
                firstNameField.setText("");
                lastNameField.setText("");
                teamField.setText("");
                JOptionPane.showMessageDialog(parent, "No fan found with ID: " + id, "Not Found", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "Fan ID must be a valid integer.", "Invalid ID", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reads all four fields and updates the corresponding fan row in MySQL.
     */
    private void handleUpdate(JFrame parent) {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "Please enter a Fan ID to update.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String favoriteTeam = teamField.getText().trim();

            Fan updatedFan = new Fan(id, firstName, lastName, favoriteTeam);
            boolean success = updateFan(updatedFan);

            if (success) {
                JOptionPane.showMessageDialog(parent, "Fan record updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(parent, "Update failed. Verify that Fan ID " + id + " exists.", "Update Failed", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "Fan ID must be a valid integer.", "Invalid ID", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Opens a JDBC connection to the local databasedb MySQL database.
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * Retrieves a single Fan record by primary key ID.
     */
    private Fan getFan(int id) {
        String sql = "SELECT ID, firstname, lastname, favoriteteam FROM fans WHERE ID = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Fan(
                        rs.getInt("ID"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getString("favoriteteam")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error fetching fan: " + e.getMessage());
        }
        return null;
    }

    /**
     * Updates an existing Fan record in the fans table by ID.
     */
    private boolean updateFan(Fan fan) {
        String sql = "UPDATE fans SET firstname = ?, lastname = ?, favoriteteam = ? WHERE ID = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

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

/**
 * Helper model class representing a single row from the fans table.
 */
class Fan {
    private int id;
    private String firstName;
    private String lastName;
    private String favoriteTeam;

    public Fan(int id, String firstName, String lastName, String favoriteTeam) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.favoriteTeam = favoriteTeam;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFavoriteTeam() { return favoriteTeam; }
    public void setFavoriteTeam(String favoriteTeam) { this.favoriteTeam = favoriteTeam; }

    @Override
    public String toString() {
        return id + ": " + firstName + " " + lastName + " (" + favoriteTeam + ")";
    }
}