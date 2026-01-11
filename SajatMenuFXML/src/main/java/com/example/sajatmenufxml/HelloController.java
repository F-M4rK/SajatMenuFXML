package com.example.sajatmenufxml;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick () {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
    @FXML
    protected void onImageOpenClick(){
        Image image = new Image("virag.png");
        ImageView imageview = new ImageView();
        imageview.setImage(image);
    }
    @FXML
    protected void onImageCloseClick(){
        ImageView imageview = new ImageView();
        imageview.setVisible(false);
    }
    @FXML
    protected void onRed(){
        StackPane stackPane =new StackPane();
        BackgroundFill colorFill = new BackgroundFill(
                Color.RED, // Background color
                CornerRadii.EMPTY, // No rounded corners
                Insets.EMPTY // No padding inside background
        );
        Background colorBackground = new Background(colorFill);
        // Apply color background
        stackPane.setBackground(colorBackground);
    }
    @FXML
    protected void onBlue(){
        StackPane stackPane =new StackPane();
        BackgroundFill colorFill = new BackgroundFill(
                Color.BLUE, // Background color
                CornerRadii.EMPTY, // No rounded corners
                Insets.EMPTY // No padding inside background
        );
        Background colorBackground = new Background(colorFill);
        // Apply color background
        stackPane.setBackground(colorBackground);
    }
    @FXML
    protected void onGreen(){
        StackPane stackPane =new StackPane();
        BackgroundFill colorFill = new BackgroundFill(
                Color.GREEN, // Background color
                CornerRadii.EMPTY, // No rounded corners
                Insets.EMPTY // No padding inside background
        );
        Background colorBackground = new Background(colorFill);
        // Apply color background
        stackPane.setBackground(colorBackground);
    }

}