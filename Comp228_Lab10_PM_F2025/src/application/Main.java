package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane pane = new BorderPane();

			CustomGridPaneCenter customCenter = new CustomGridPaneCenter();
			pane.setCenter(customCenter);

			Scene scene = new Scene(pane);
			primaryStage.setTitle("COMP228 | Lab 10 | Pierre Moreau");
			primaryStage.setScene(scene);
			primaryStage.show();
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
