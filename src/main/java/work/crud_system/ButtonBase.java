package work.crud_system;

import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ButtonBase {
    //Objeto Button
    private Button baseButton;

    //Construir botones al crear la clase
    public ButtonBase(int sizeX, int sizeY, int x, int y){
        buildButton(sizeX, sizeY, x, y);
    }

    //Construir Button
    private void buildButton(int sizeX, int sizeY, int x, int y){
        baseButton = new Button();
        baseButton.setPrefHeight(sizeY);
        baseButton.setPrefWidth(sizeX);
        baseButton.setVisible(true);
        baseButton.setLayoutX(x);
        baseButton.setLayoutY(y);
        baseButton.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        baseButton.setStyle(
                "-fx-background-color: rgba(255, 255, 255);" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 7px;" +
                        "-fx-border-radius: 20;" +
                        "-fx-background-radius: 25;"
        );
    }

    //Regresar Button
    public Button getButton(){
        return baseButton;
    }
}