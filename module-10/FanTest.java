/**
 * Eric Sengvanhpheng
 * CSD 420 - Module 10 Programming Assignment
 * December 2026
 * Purpose: Console test driver verifying SELECT and UPDATE operations in FanDB.
*/
public class FanTest {

    /**
     * Tests fetching a fan record, updating its fields in MySQL, and restoring original values.
     */
    public static void main(String[] args) {
        FanDB db = new FanDB();

        System.out.println("--- 1. Testing Display (SELECT) ---");
        Fan fan = db.getFan(1);
        if (fan != null) {
            System.out.println("Fetched: " + fan);
        } else {
            System.out.println("Failed: Could not find Fan ID 1.");
            return;
        }

        // Save original values so we can restore the database state after testing
        String originalFirst = fan.getFirstName();
        String originalLast = fan.getLastName();
        String originalTeam = fan.getFavoriteTeam();

        System.out.println("\n--- 2. Testing Update (UPDATE) ---");
        fan.setFirstName("TestFirst");
        fan.setLastName("TestLast");
        fan.setFavoriteTeam("TestTeam");

        boolean updated = db.updateFan(fan);
        System.out.println("Update executed: " + updated);

        Fan verifyFan = db.getFan(1);
        System.out.println("After update in DB: " + verifyFan);

        System.out.println("\n--- 3. Restoring Original Data ---");
        verifyFan.setFirstName(originalFirst);
        verifyFan.setLastName(originalLast);
        verifyFan.setFavoriteTeam(originalTeam);
        db.updateFan(verifyFan);
        System.out.println("Restored: " + db.getFan(1));
    }
}