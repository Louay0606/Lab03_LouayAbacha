/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab03_louayabacha;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 *
 * @author 6313901
 */
public class Lab03_LouayAbacha  extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
        
    }
    @Override
 public void start(Stage primaryStage) {
 Button btn1 = new Button("Click Me!");
 Button btn2 = new Button("No, Click Me!");
 EventHandler<ActionEvent> handler = event -> {
 Button source = (Button) event.getSource();// returns the button that was clicked.
 System.out.println(source.getText() + " was clicked.");
 };
 // The same event handler is attached to both buttons
btn1.setOnAction(handler);
 btn2.setOnAction(handler);
 HBox root = new HBox(10, btn1, btn2);
 Scene scene = new Scene(root, 300, 100);
 primaryStage.setScene(scene);
 primaryStage.setTitle("Event Handler Lab");
 primaryStage.show();
    
}
}