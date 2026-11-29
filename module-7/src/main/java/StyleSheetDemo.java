import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.geometry.Pos;

/**
 * Demonstrates styling JavaFX panes and circle shapes using an external
 * CSS stylesheet (mystyle.css) with style classes and IDs.
 * 
 * Course: CSD 420 - Advanced Java
 * Assignment: Module 7 - Java FX CSS styling
 * Date: November 2026
 * 
 * @author Eric Sengvanhpheng
 * @version 1.0
 */
public class StyleSheetDemo extends Application {
    
    /** 
     * Builds the primary scene, attaches the external CSS stylesheet, and 
     * displays the application window
     * 
     * @param primaryStage the main window stage provided by the JavaFX runtime 
     */
    @Override
    public void start(Stage primaryStage) {
        // Wrap the root HBox layout in a 400x250 scene and link mystyle.css
      Scene scene = new Scene(createContent(), 400, 250);
      scene.getStylesheets().add(getClass().getResource("mystyle.css").toExternalForm());
  
      primaryStage.setTitle("StyleSheetDemo");
      primaryStage.setScene(scene);
      primaryStage.show();
    }

    /**
     * Creates the horizontal layout containing one bordered pane and four
     * circles styled via CSS classes and IDs.
     * 
     * @return an HBox containing both styled panes and their child circles
     */
    public HBox createContent() {
      HBox hBox = new HBox(5);
      hBox.setAlignment(Pos.CENTER);
        
      // StackPane: Contains first circle with border
      StackPane pane1 = new StackPane();
      Circle circle1 = new Circle(30);
      Circle circle2 = new Circle( 30);
      Circle circle3 = new Circle(30);
      pane1.getChildren().addAll(circle1);
      pane1.getStyleClass().add("border");
        
      // Apply .plaincircle class to white circles and #redcircle ID to the third
      circle1.getStyleClass().add("plaincircle");
      circle2.getStyleClass().add("plaincircle");
      circle3.setId("redcircle");
        
      
      Circle circle4 = new Circle( 30);
      circle4.getStyleClass().add("plaincircle");
      circle4.setId("greencircle");
  
      hBox.getChildren().addAll(pane1, circle2, circle3, circle4);
      return hBox;
    }

    /**
     * Launches the JavaFX application
     * 
     * @param args command-line arguments passed at startup
     */
  public static void main(String[] args) {

    launch(args);
  }
}
