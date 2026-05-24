import java.io.IOException;
import javafx.application.Application;//base class for javaFX
import javafx.fxml.FXMLLoader;//loades FXML file
import javafx.scene.Parent;//root node
import javafx.scene.Scene;//container
import javafx.stage.Stage;//top level window

public class Prg1 extends Application { 
    @Override
    public void start(Stage primaryStage) //sets up the main window
    {
    Parent root;
    try {
    root = FXMLLoader.load(getClass().getResource ("MainScene.fxml"));
    Scene scene = new Scene(root);
    primaryStage.setTitle("Teaching Aid");
    primaryStage.setScene(scene);
    primaryStage.show();
    } 
    catch (IOException e) {
    e.printStackTrace();
    }
 } 
 
    public static void main(String[] args) { 
        launch(args);//A static method from Application
    }

}