package work.crud_system;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LabelBase {
    //Objeto Button
    private Label baseLabel;

    //Construir botones al crear la clase
    public LabelBase(int sizeX, int sizeY, int x, int y){
        buildButton(sizeX, sizeY, x, y);
    }

    //Construir Button
    private void buildButton(int sizeX, int sizeY, int x, int y){
        baseLabel = new Label();
        baseLabel.setPrefHeight(sizeY);
        baseLabel.setPrefWidth(sizeX);
        baseLabel.setVisible(true);
        baseLabel.setAlignment(Pos.CENTER);
        baseLabel.setLayoutX(x);
        baseLabel.setLayoutY(y);
        baseLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        baseLabel.setStyle(
                "-fx-background-color: rgba(255, 255, 255);" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 7px;" +
                        "-fx-border-radius: 20;" +
                        "-fx-background-radius: 25;"
        );
    }

    //Regresar Button
    public Label getLabel(){
        return baseLabel;
    }
}