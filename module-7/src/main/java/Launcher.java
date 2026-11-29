/**
 * Entry point wrapper that launches StyleSheetDemo without triggering JavaFX 
 * module-path errors on JDK21+
 * 
 * Course: CSD 420 - Advanced Java
 * Assignment: Module 7 - JavaFX CSS styling
 * Date: November 2026
 * 
 * @author Eric Sengvanhpheng
 * @version 1.0
 */
public class Launcher {

    /**
     * Delegates application startup to StyleSheetDemo.main.
     * 
     * @param args command-line arguments passed at startup
     */
    public static void main(String[] args) {
        StyleSheetDemo.main(args);
    }
}