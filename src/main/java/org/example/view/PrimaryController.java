package org.example.view;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.App;
import org.example.controller.JarmuController;
import org.example.model.Jarmu;

public class PrimaryController implements Initializable {

    @FXML
    private TableView<Jarmu> tabla;

    @FXML
    private TableColumn<Jarmu, String> rendszamCol;

    @FXML
    private TableColumn<Jarmu, String> kategoriaCol;

    @FXML
    private TableColumn<Jarmu, Boolean> muszakiCol;

    private final JarmuController controller = JarmuController.getInstance();



    //@FXML
    //private void switchToSecondary() throws IOException {
    //    App.setRoot("secondary");
    //}

    private void load(){
        tabla.setItems(FXCollections.observableArrayList(controller.findAll()));
    }

    @FXML
    public void ujJarmu() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/secondary.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.showAndWait();
        load();
    }

    @FXML
    public void refresh() {
        load();
    }

    @Override @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        rendszamCol.setCellValueFactory(new PropertyValueFactory<>("rendszam"));
        kategoriaCol.setCellValueFactory(new PropertyValueFactory<>("kategoria"));
        muszakiCol.setCellValueFactory(new PropertyValueFactory<>("muszaki"));

        load();

    }
}
