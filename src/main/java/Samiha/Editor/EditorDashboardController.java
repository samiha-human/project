package Samiha.Editor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;

public class EditorDashboardController
{
    @FXML
    private AnchorPane partialPane;
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void approveorrejectreadercommentsOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void sendFeedbackOnaction(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Samiha/Editor/sendFeedback.fxml"));
            Node node = loader.load();
            partialPane.getChildren().setAll(node);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void removeOnaction(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void archiveOnAction (ActionEvent actionEvent){
        }

    @javafx.fxml.FXML
    public void searchOnaction (ActionEvent actionEvent){
        }

    @javafx.fxml.FXML
    public void reviewOnaction (ActionEvent actionEvent){
        }




}