/*
 * Eric Sengvanhpheng
 * CSD 420 - Module 10 Programming Assignment
 * December 2026
 * Purpose: This class represents a fan of a sports team.
 */

/**
 * Constructor for Fan object with all database fields.
 */
public class Fan {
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

    /**
     * Returns a formatted string of the fan record.
     */
    @Override
    public String toString() {
        return id + ": " + firstName + " " + lastName + " (" + favoriteTeam + ")";
    }
}