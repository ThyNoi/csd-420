import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

/**
 * JUnit 5 test suite verifying stylesheet loading, pane border classes, and
 * circle style classes and IDs in StyleSheetDemo.
 *
 * Course: CSD 420 - Advanced Java
 * Assignment: Module 7 - JavaFX CSS Styling
 * Date: November 2026
 *
 * @author Eric Sengvanhpheng
 * @version 1.0
 */
public class StyleSheetDemoTest {
    
    /**
     * Verifies that mystyle.css is present on the classpath and loads cleanly.
     */
    @Test
    public void testStylesheetExists() {
        // Check that mystyle.css isn't null
        assertNotNull(StyleSheetDemo.class.getResource("mystyle.css"));
    }

    /**
     *  Verifies that container pane receives the "border" style class.
     */
    @Test
    public void testPaneBorders() {
        StyleSheetDemo demo = new StyleSheetDemo();
        HBox root = demo.createContent();

        Pane pane1 = (Pane) root.getChildren().get(0);

        // Verify pane1 has the "border" style class
        assertTrue(pane1.getStyleClass().contains("border"));
    }
    
    /**
     * Verifies that all four circles receive their expected CSS classes and IDs.
     */
    @Test
    public void testCircleStylesAndIds() {
        StyleSheetDemo demo = new StyleSheetDemo();
        HBox root = demo.createContent();

        Pane pane1 = (Pane) root.getChildren().get(0);

        // Grab circle1 from pane1 and circles 2-4 from the root HBox
        Circle circle1 = (Circle) pane1.getChildren().get(0);
        Circle circle2 = (Circle) root.getChildren().get(1);
        Circle circle3 = (Circle) root.getChildren().get(2);
        Circle circle4 = (Circle) root.getChildren().get(3);

        assertTrue(circle1.getStyleClass().contains("plaincircle"));
        assertTrue(circle2.getStyleClass().contains("plaincircle"));
        assertTrue(circle4.getStyleClass().contains("plaincircle"));
        assertEquals("redcircle", circle3.getId());
        assertEquals("greencircle", circle4.getId());
    }
}