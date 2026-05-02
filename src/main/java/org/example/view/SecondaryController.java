package org.example.view;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.controller.JarmuController;
import org.example.model.Jarmu;

public class SecondaryController implements Initializable {

    @FXML
    private TextField rendszamT;

    @FXML
    private ComboBox<Jarmu.Kategoria> kategoriaC;

    @FXML
    private CheckBox muszakiC;

    private final JarmuController controller = JarmuController.getInstance();

    //@FXML
    //private void switchToPrimary() throws IOException {
    //    App.setRoot("primary");
    //}
    @FXML
    public void save(ActionEvent actionEvent) {
        String rendszam = rendszamT.getText();
        Jarmu.Kategoria kategoria = kategoriaC.getValue();
        boolean muszaki = muszakiC.isSelected();

        if(rendszam == null || kategoria == null || rendszam.isBlank()){
            showError("Minden mezőt tölts ki!");
            return;
        }

        if(!Pattern.matches("^[A-Z]{3}[0-9]{3}$", rendszam)){
            showError("Hibás rendszám! ");
            return;
        }

        Jarmu jarmu=new Jarmu();
        jarmu.setKategoria(kategoria);
        jarmu.setRendszam(rendszam);
        jarmu.setMuszaki(muszaki);

        if(controller.add(jarmu)){
            showInfo("Sikeres mentés!");
            clear();
        }else{
            showError("Sikertelen mentés!");
        }

    }

    private void showInfo(String msg){
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg);
        alert.showAndWait();
    }

    private void showError(String msg){
        Alert alert = new Alert(Alert.AlertType.ERROR, msg);
        alert.showAndWait();
    }

    private void clear(){
        rendszamT.clear();
        kategoriaC.setValue(kategoriaC.getItems().getFirst());
        muszakiC.setSelected(false);

    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        kategoriaC.getItems().addAll(Jarmu.Kategoria.values());
        kategoriaC.setValue(kategoriaC.getItems().getFirst());
    }
}