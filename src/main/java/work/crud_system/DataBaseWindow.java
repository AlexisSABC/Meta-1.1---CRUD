package work.crud_system;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import java.sql.*;

import java.util.ArrayList;

public class DataBaseWindow {
    //Ventana principal
    private Pane root;

    //Diversas ventanas
    private Pane menuWindow;
    private Pane createWindow;
    private Pane readWindow;
    private Pane updateWindow;
    private Pane deleteWindow;

    //Datos de conexion a Base de Datos
    private static final String URL = "jdbc:mariadb://localhost:3306/book";
    private static final String USER = "bookuser";
    private static final String PASSWORD = "passAB1";

    private Connection link;

    //Datos recuperados de Base de Datos
    private ArrayList<Person> peopleData;
    private ArrayList<Phone> phoneData;

    private TableView<Person> peopleTable;
    private TableView<Phone> phoneTable;

    //Inicializar
    public DataBaseWindow(){
        //Inicializar conexion a Base de Datos
        try{
            Class.forName("org.mariadb.jdbc.Driver");
            link = DriverManager.getConnection(URL, USER, PASSWORD);

        }catch(Exception e){
            System.err.println("DataBase error: " + e);
        }

        //Crear objetos
        peopleData = new ArrayList<>();
        phoneData = new ArrayList<>();
        root = new Pane();
        menuWindow = new Pane();
        createWindow = new Pane();
        readWindow = new Pane();
        updateWindow = new Pane();
        deleteWindow = new Pane();
        peopleTable = new TableView<>();
        phoneTable = new TableView<>();

        //Agregar a Pane root
        root.getChildren().addAll(menuWindow, createWindow, readWindow, updateWindow, deleteWindow);

        //Visibilidad de ventanas
        menuWindow.setVisible(true);
        createWindow.setVisible(false);
        readWindow.setVisible(false);
        updateWindow.setVisible(false);
        deleteWindow.setVisible(false);

        //Crear menus
        buildMainWindow();
        buildCreateWindow();
        buildReadWindow();
        buildUpdateWindow();
        buildDeleteWindow();
    }

    //Construir ventana principal
    private void buildMainWindow(){
        //X y Y global
        int x = (1200 - 450) / 2;
        int y = (600 - 240) / 2;

        //Botones del CRUD
        Button createBTN = new ButtonBase(200, 80, x ,y).getButton();
        createBTN.setText("Agregar");

        Button readBTN = new ButtonBase(200, 80, x + 250, y).getButton();
        readBTN.setText("Consultar");

        Button updateBTN = new ButtonBase(200, 80, x, y + 120).getButton();
        updateBTN.setText("Actualizar");

        Button deleteBTN = new ButtonBase(200, 80, x + 250, y + 120).getButton();
        deleteBTN.setText("Eliminar");

        menuWindow.getChildren().addAll(createBTN, readBTN, updateBTN, deleteBTN);
        menuWindow.setPrefWidth(1200);
        menuWindow.setPrefHeight(600);
        menuWindow.setStyle("-fx-background-color: #bdbdbd;");

        //Eventos de ventanas
        createBTN.setOnAction(e -> {
            menuWindow.setVisible(false);
            createWindow.setVisible(true);
        });

        readBTN.setOnAction(e -> {
            loadData();

            menuWindow.setVisible(false);
            readWindow.setVisible(true);
        });

        updateBTN.setOnAction(e -> {
            menuWindow.setVisible(false);
            updateWindow.setVisible(true);
        });

        deleteBTN.setOnAction(e -> {
            menuWindow.setVisible(false);
            deleteWindow.setVisible(true);
        });
    }

    //Construir ventana CREATE
    private void buildCreateWindow(){
        //Globales
        int x = 200;
        int y = 100;

        //Etiquetas
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Agregar elemento");

        Label nameLB = new LabelBase(180, 60, x, y).getLabel();
        nameLB.setText("Nombre: ");
        nameLB.setStyle("");

        Label addressLB = new LabelBase(180, 60, x, y + 60).getLabel();
        addressLB.setText("Dirección: ");
        addressLB.setStyle("");

        Label phoneAmountLB = new LabelBase(180, 60, x, y + 120).getLabel();
        phoneAmountLB.setText("N. de Telefonos: ");
        phoneAmountLB.setStyle("");

        //Dinamicos
        TextField nameField = new TextFieldBase(180, 22, x + 150, y + 10).getField();
        nameField.setPromptText("Nombre...");

        TextField addressField = new TextFieldBase(180, 22, x + 150, (y + 10) + 60).getField();
        addressField.setPromptText("Dirección...");

        ComboBox<Integer> phoneAmountBox = new ComboBox<>();
        phoneAmountBox.setPrefWidth(100);
        phoneAmountBox.setPrefHeight(30);
        phoneAmountBox.setLayoutX(x + 180);
        phoneAmountBox.setLayoutY((y + 10) + 125);
        phoneAmountBox.getItems().addAll(
                0,
                1,
                2,
                3,
                4,
                5
        );
        phoneAmountBox.setValue(0);

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getButton();
        acceptBTN.setText("Guardar");

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getButton();
        returnBTN.setText("Regresar");

        //Eventos
        acceptBTN.setDisable(true);
        ArrayList<Label> phoneArray = new ArrayList<>();
        ArrayList<TextField> phoneFieldArray = new ArrayList<>();

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(nameField.getText().isEmpty() || addressField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        addressField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(nameField.getText().isEmpty() || addressField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        phoneAmountBox.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = phoneAmountBox.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 400, y + (i * 50)).getLabel();
                pLab.setText("Telefono " + (i + 1) + ": ");
                pLab.setStyle("");
                createWindow.getChildren().add(pLab);
                phoneArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 550, (y + 12) + (i * 50)).getField();
                nField.setPromptText("Numero...");
                createWindow.getChildren().add(nField);
                phoneFieldArray.add(nField);
            }
        });

        acceptBTN.setOnAction(e -> {
            //Guardar datos en Base de Datos Personas
            String sqlInsert1 = "INSERT INTO Personas (nombre, direccion) VALUES (?, ?)";
            int personID = -1;

            try(PreparedStatement sts = link.prepareStatement(sqlInsert1, Statement.RETURN_GENERATED_KEYS)){
                sts.setString(1, nameField.getText());
                sts.setString(2, addressField.getText());
                sts.executeUpdate();

                ResultSet idGen = sts.getGeneratedKeys();
                if(idGen.next()){
                    int generated = idGen.getInt(1);
                    personID = generated;
                }

            }catch(Exception ex){
                System.err.println("Error al insertar en Personas: " + ex);
            }

            //Guardar datos en Base de Datos Telefonos
            String sqlInsert2 = "INSERT INTO Telefonos (personalID, telefono) VALUES (?, ?)";
            try(PreparedStatement sts = link.prepareStatement(sqlInsert2)){
                for(int i = 0; i < phoneFieldArray.size(); i++){
                    sts.setInt(1, personID);
                    sts.setString(2, phoneFieldArray.get(i).getText());
                    sts.executeUpdate();
                }

            }catch(Exception ex){
                System.err.println("Error al insertar en Telefonos: " + ex);
            }

            //Reset de objetos
            createWindow.setVisible(false);
            menuWindow.setVisible(true);
            nameField.setText("");
            addressField.setText("");
            phoneAmountBox.setValue(0);

            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        returnBTN.setOnAction(e -> {
            createWindow.setVisible(false);
            menuWindow.setVisible(true);
            nameField.setText("");
            addressField.setText("");
            phoneAmountBox.setValue(0);

            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        createWindow.getChildren().addAll(title, nameLB, addressLB, phoneAmountLB);
        createWindow.getChildren().addAll(nameField, addressField, phoneAmountBox);
        createWindow.getChildren().addAll(acceptBTN, returnBTN);

        createWindow.setPrefWidth(1200);
        createWindow.setPrefHeight(600);
        createWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Construir ventana READ
    private void buildReadWindow(){
        //Titulo
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Lista de personas");

        //Tabla de personas
        TableColumn<Person, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(80);

        TableColumn<Person, String> nameCol = new TableColumn<>("Nombre");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(300);

        TableColumn<Person, String> addressCol = new TableColumn<>("Dirección");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressCol.setPrefWidth(420);

        peopleTable.getColumns().addAll(idCol, nameCol, addressCol);

        peopleTable.setLayoutX(50);
        peopleTable.setLayoutY(100);
        peopleTable.setPrefWidth(800);

        //Tabla de telefonos
        TableColumn<Phone, String> idColPhone = new TableColumn<>("ID");
        idColPhone.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColPhone.setPrefWidth(60);

        TableColumn<Phone, String> personalIDCol = new TableColumn<>("ID Persona");
        personalIDCol.setCellValueFactory(new PropertyValueFactory<>("personalID"));
        personalIDCol.setPrefWidth(80);

        TableColumn<Phone, String> phoneCol = new TableColumn<>("Telefono");
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("number"));
        phoneCol.setPrefWidth(120);

        phoneTable.getColumns().addAll(idColPhone, personalIDCol, phoneCol);

        phoneTable.setLayoutX(890);
        phoneTable.setLayoutY(100);
        phoneTable.setPrefWidth(260);

        //Regresar
        Button returnBTN = new ButtonBase(400, 60, (1200 - 400) / 2, 520).getButton();
        returnBTN.setText("Regresar");

        returnBTN.setOnAction(e -> {
            readWindow.setVisible(false);
            menuWindow.setVisible(true);
        });

        readWindow.getChildren().addAll(peopleTable, phoneTable);
        readWindow.getChildren().addAll(title, returnBTN);

        readWindow.setPrefWidth(1200);
        readWindow.setPrefHeight(600);
        readWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Construir ventana UPDATE
    private void buildUpdateWindow(){
        //Globales
        int x = 200;
        int y = 100;

        //Etiquetas
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Modificar elemento");

        Label idLB = new LabelBase(180, 60, x, y).getLabel();
        idLB.setText("ID: ");
        idLB.setStyle("");

        Label nameLB = new LabelBase(180, 60, x, y + 60).getLabel();
        nameLB.setText("Nombre: ");
        nameLB.setStyle("");

        Label addressLB = new LabelBase(180, 60, x, y + 120).getLabel();
        addressLB.setText("Direccion: ");
        addressLB.setStyle("");

        Label phoneAmountLB = new LabelBase(180, 60, x, y + 180).getLabel();
        phoneAmountLB.setText("N. de Telefonos: ");
        phoneAmountLB.setStyle("");

        //Campos de texto
        TextField idField = new TextFieldBase(180, 22, x + 120, y + 10).getField();
        idField.setPromptText("ID...");

        TextField nameField = new TextFieldBase(180, 22, x + 150, (y + 10) + 60).getField();
        nameField.setPromptText("Nombre...");

        TextField addressField = new TextFieldBase(180, 22, x + 150, (y + 10) + 120).getField();
        addressField.setPromptText("Dirección...");

        ComboBox<Integer> phoneAmountBox = new ComboBox<>();
        phoneAmountBox.setPrefWidth(100);
        phoneAmountBox.setPrefHeight(30);
        phoneAmountBox.setLayoutX(x + 180);
        phoneAmountBox.setLayoutY((y + 10) + 185);
        phoneAmountBox.getItems().addAll(
                0,
                1,
                2,
                3,
                4,
                5
        );
        phoneAmountBox.setValue(0);

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getButton();
        acceptBTN.setText("Actualizar");
        acceptBTN.setDisable(true);

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getButton();
        returnBTN.setText("Regresar");

        //Eventos
        ArrayList<Label> phoneArray = new ArrayList<>();
        ArrayList<TextField> phoneFieldArray = new ArrayList<>();

        idField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty() || nameField.getText().isEmpty() || addressField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty() || nameField.getText().isEmpty() || addressField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        addressField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty() || nameField.getText().isEmpty() || addressField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        phoneAmountBox.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = phoneAmountBox.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < phoneArray.size(); i++){
                updateWindow.getChildren().remove(phoneArray.get(i));
                updateWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 400, y + (i * 50)).getLabel();
                pLab.setText("Telefono " + (i + 1) + ": ");
                pLab.setStyle("");
                updateWindow.getChildren().add(pLab);
                phoneArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 550, (y + 12) + (i * 50)).getField();
                nField.setPromptText("Numero...");
                updateWindow.getChildren().add(nField);
                phoneFieldArray.add(nField);
            }
        });

        acceptBTN.setOnAction(e -> {
            //Eliminar telefonos antiguos del ID
            String deleteCommand = "DELETE FROM Telefonos WHERE personalID = ?";
            int existID = -1;

            try (PreparedStatement pstmt = link.prepareStatement(deleteCommand)) {
                pstmt.setInt(1, Integer.parseInt(idField.getText()));
                existID = pstmt.executeUpdate();

            } catch (SQLException ex) {
                System.err.println("Error al eliminar: " + ex);
            }

            if(existID != 0){
                //Actualizar Base de Datos Personas
                String sqlUpdater = "UPDATE Personas SET nombre = ?, direccion = ? WHERE id = ?";

                try (PreparedStatement pstmt = link.prepareStatement(sqlUpdater)) {
                    pstmt.setString(1, nameField.getText());
                    pstmt.setString(2, addressField.getText());
                    pstmt.setInt(3, Integer.parseInt(idField.getText()));
                    pstmt.executeUpdate();

                } catch (SQLException ex) {
                    System.err.println("Error al actualizar: " + ex);
                }

                //Actualizar Base de Datos Telefonos
                String sqlInsert = "INSERT INTO Telefonos (personalID, telefono) VALUES (?, ?)";
                try(PreparedStatement sts = link.prepareStatement(sqlInsert)){
                    for(int i = 0; i < phoneFieldArray.size(); i++){
                        sts.setInt(1, Integer.parseInt(idField.getText()));
                        sts.setString(2, phoneFieldArray.get(i).getText());
                        sts.executeUpdate();
                    }

                }catch(Exception ex){
                    System.err.println("Error al insertar en Telefonos: " + ex);
                }
            }

            updateWindow.setVisible(false);
            menuWindow.setVisible(true);

            //Reset de objetos
            idField.setText("");
            nameField.setText("");
            addressField.setText("");
            phoneAmountBox.setValue(0);

            for(int i = 0; i < phoneArray.size(); i++){
                updateWindow.getChildren().remove(phoneArray.get(i));
                updateWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        returnBTN.setOnAction(e -> {
            updateWindow.setVisible(false);
            menuWindow.setVisible(true);

            //Reset de objetos
            idField.setText("");
            nameField.setText("");
            addressField.setText("");
            phoneAmountBox.setValue(0);

            for(int i = 0; i < phoneArray.size(); i++){
                updateWindow.getChildren().remove(phoneArray.get(i));
                updateWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        updateWindow.getChildren().addAll(title, idLB, nameLB, addressLB, phoneAmountLB);
        updateWindow.getChildren().addAll(idField, nameField, addressField, phoneAmountBox);
        updateWindow.getChildren().addAll(acceptBTN, returnBTN);

        updateWindow.setPrefWidth(1200);
        updateWindow.setPrefHeight(600);
        updateWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Construir ventana DELETE
    private void buildDeleteWindow(){
        //Titulo
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Eliminar elemento");

        //Campo Nombre
        Label nameLB = new LabelBase(400, 60, (1200 - 400) / 2, 100).getLabel();
        nameLB.setText("ID de persona a eliminar:");

        TextField idField = new TextFieldBase(400, 40, (1200 - 400) / 2, 180).getField();
        idField.setPromptText("ID...");

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getButton();
        acceptBTN.setText("Eliminar");
        acceptBTN.setDisable(true);

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getButton();
        returnBTN.setText("Regresar");

        idField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        acceptBTN.setOnAction(e -> {
            //Eliminar en Personas
            int idTarget = Integer.parseInt(idField.getText());
            String deleteCommand = "DELETE FROM Personas WHERE id = ?";

            try (PreparedStatement pstmt = link.prepareStatement(deleteCommand)) {
                pstmt.setInt(1, idTarget);
                pstmt.executeUpdate();

            } catch (SQLException ex) {
                System.err.println("Error al eliminar: " + ex);
            }

            //Eliminar en Telefonos
            String deleteCommandII = "DELETE FROM Telefonos WHERE personalID = ?";

            try (PreparedStatement pstmt = link.prepareStatement(deleteCommandII)) {
                pstmt.setInt(1, idTarget);
                pstmt.executeUpdate();

            } catch (SQLException ex) {
                System.err.println("Error al eliminar: " + ex);
            }

            //Ocultar
            deleteWindow.setVisible(false);
            menuWindow.setVisible(true);
            idField.setText("");
        });

        returnBTN.setOnAction(e -> {
            deleteWindow.setVisible(false);
            menuWindow.setVisible(true);
            idField.setText("");
        });

        deleteWindow.getChildren().addAll(title, nameLB, idField);
        deleteWindow.getChildren().addAll(acceptBTN, returnBTN);

        deleteWindow.setPrefWidth(1200);
        deleteWindow.setPrefHeight(600);
        deleteWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Cargar datos de Base de datos
    private void loadData(){
        peopleData.clear();
        phoneData.clear();

        //Recuperar Personas
        String command = "SELECT * FROM Personas";
        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(command)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                String name = recovered.getString("nombre");
                String address = recovered.getString("direccion");

                peopleData.add(new Person(id, name, address));
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de Personas: " + e);
        }

        //Recuperar Telefonos
        String commandII = "SELECT * FROM Telefonos";
        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(commandII)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                int personalID = recovered.getInt("personalID");
                String number = recovered.getString("telefono");

                phoneData.add(new Phone(id, personalID, number));
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de Telefonos: " + e);
        }

        //Cargar tablas
        ObservableList<Person> peopleList = FXCollections.observableArrayList(peopleData);
        ObservableList<Phone> phoneList = FXCollections.observableArrayList(phoneData);

        peopleTable.setItems(peopleList);
        phoneTable.setItems(phoneList);
    }

    //Regresar Pane
    public Pane getRoot(){
        return root;
    }
}