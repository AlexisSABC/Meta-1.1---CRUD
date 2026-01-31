package work.crud_system;

import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TextFieldBase {
    //Objeto Button
    private TextField baseField;

    //Construir botones al crear la clase
    public TextFieldBase(int sizeX, int sizeY, int x, int y){
        buildButton(sizeX, sizeY, x, y);
    }

    //Construir Button
    private void buildButton(int sizeX, int sizeY, int x, int y){
        baseField = new TextField();
        baseField.setPrefHeight(sizeY);
        baseField.setPrefWidth(sizeX);
        baseField.setVisible(true);
        baseField.setLayoutX(x);
        baseField.setLayoutY(y);
        baseField.setFont(Font.font("Arial", FontWeight.BOLD, 22));
    }

    //Regresar Button
    public TextField getField(){
        return baseField;
    }
}