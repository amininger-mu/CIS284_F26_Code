package fxdemo;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FXDemo extends Application {
    private int counter = 0;
    private Label countLabel;

    public void handleButton(ActionEvent e) {
        counter++;
        countLabel.setText("Clicked " + counter + " times");
    }

    @Override
    public void start(Stage stage) throws Exception {
        Label greeting = new Label("Hello There!");
        Button button = new Button("Click Me");
        countLabel = new Label("Clicked 0 Times");


        VBox vbox = new VBox(10, greeting, button, countLabel);

        vbox.setStyle("-fx-font-size: 28px");
        vbox.setAlignment(Pos.CENTER);
        button.setMaxWidth(200);
        button.setOnAction(this::handleButton);


        // Make Scene with root layout, width, height
        Scene scene = new Scene(vbox, 300, 400);
        stage.setScene(scene);
        stage.show();

    }
    
    public static void main(String[] args) {
        launch(args);
    }

}
