/*
 * Eric Sengvanhpheng
 * CSD 420 - Module 10 Programming Assignment
 * December 2026
 * Purpose: Swing GUI allowing users to look up and update fan records by ID.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FanGUI extends JFrame {

    private FanDB fanDB = new FanDB();

    private JLabel lblId = new JLabel("ID:");
    private JLabel lblFirstName = new JLabel("First Name:");
    private JLabel lblLastName = new JLabel("Last Name:");
    private JLabel lblFavoriteTeam = new JLabel("Favorite Team:");

    private JTextField txtId = new JTextField("");
    private JTextField txtFirstName = new JTextField("");
    private JTextField txtLastName = new JTextField("");
    private JTextField txtFavoriteTeam = new JTextField("");

    private JButton btnDisplay = new JButton("Display");
    private JButton btnUpdate = new JButton("Update");

    public FanGUI() {
        super("Fan Database");
    }

    /**
     * Configures the JFrame layout, positions components, and attaches button listeners.
     */
    public void launchJFrame() {
        setSize(400, 280);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Color.white);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Positioning labels
        lblId.setBounds(new Rectangle(40, 20, 110, 25));
        lblFirstName.setBounds(new Rectangle(40, 55, 110, 25));
        lblLastName.setBounds(new Rectangle(40, 90, 110, 25));
        lblFavoriteTeam.setBounds(new Rectangle(40, 125, 110, 25));

        // Positioning editable text fields
        txtId.setBounds(new Rectangle(160, 20, 170, 25));
        txtFirstName.setBounds(new Rectangle(160, 55, 170, 25));
        txtLastName.setBounds(new Rectangle(160, 90, 170, 25));
        txtFavoriteTeam.setBounds(new Rectangle(160, 125, 170, 25));

        // Positioning buttons
        btnDisplay.setBounds(new Rectangle(70, 180, 110, 30));
        btnUpdate.setBounds(new Rectangle(200, 180, 110, 30));

        getContentPane().add(lblId);
        getContentPane().add(lblFirstName);
        getContentPane().add(lblLastName);
        getContentPane().add(lblFavoriteTeam);

        getContentPane().add(txtId);
        getContentPane().add(txtFirstName);
        getContentPane().add(txtLastName);
        getContentPane().add(txtFavoriteTeam);

        getContentPane().add(btnDisplay);
        getContentPane().add(btnUpdate);

        // Fetch fan record by ID and populate text fields
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    Fan fan = fanDB.getFan(id);

                    if (fan != null) {
                        txtFirstName.setText(fan.getFirstName());
                        txtLastName.setText(fan.getLastName());
                        txtFavoriteTeam.setText(fan.getFavoriteTeam());
                    } else {
                        JOptionPane.showMessageDialog(null, "No fan found with ID: " + id);
                        txtFirstName.setText("");
                        txtLastName.setText("");
                        txtFavoriteTeam.setText("");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid numeric ID.");
                }
            }
        });

        // Read edited text fields and persist changes to MySQL
        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    String first = txtFirstName.getText().trim();
                    String last = txtLastName.getText().trim();
                    String team = txtFavoriteTeam.getText().trim();

                    Fan updatedFan = new Fan(id, first, last, team);
                    boolean success = fanDB.updateFan(updatedFan);

                    if (success) {
                        JOptionPane.showMessageDialog(null, "Fan record updated!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Update failed. Make sure ID " + id + " exists.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid numeric ID.");
                }
            }
        });

        setVisible(true);
    }

    /**
     * Entry point to launch the Fan Database GUI.
     */
    public static void main(String[] args) {
        FanGUI gui = new FanGUI();
        gui.launchJFrame();
    }
}