package be.kdg.portfolio.ex3.view.main;

import be.kdg.portfolio.ex3.model.DiceThrowsSimulator;
import be.kdg.portfolio.ex3.view.about.AboutPresenter;
import be.kdg.portfolio.ex3.view.about.AboutView;
import be.kdg.portfolio.ex3.view.results.ResultsPresenter;
import be.kdg.portfolio.ex3.view.results.ResultsView;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.sql.SQLException;

public class MainScreenPresenter {

    private DiceThrowsSimulator model;
    private MainScreenView view;


    public MainScreenPresenter(DiceThrowsSimulator model, MainScreenView view) {
        this.model = model;
        this.view = view;
        EventHandlers();
        updateView();
        try {
            this.model.recreateDiceTable();}
        catch (SQLException ex){
            handleSQLException(ex);
        }
    }


    private void EventHandlers() {
        view.getBtnGenerate().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                int maxValue = (int)view.getSpinnerMax().getValue();
                int minValue = (int)view.getSpinnerMin().getValue();
                if ((int)view.getSpinnerMax().getValue() <= (int)view.getSpinnerMin().getValue()) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Minimal value must be greater than maximum value.");
                    alert.showAndWait();
                }
                else {
                    try {
                        model.multiSidedDiceThrow(minValue,maxValue);
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    model.getDice().getNewDiceValue();


                    view.getNumberTens().setImage(new Image("/images/number" + model.getMultiSidedDiceValue() / 10 + ".JPG"));
                    view.getNumberUnit().setImage(new Image( "/images/number" + model.getMultiSidedDiceValue() % 10 + ".JPG"));
                    updateView();
                }

            }
        });

        view.getExit().setOnAction(event -> {
            handleCloseEvent(event);
                });

        view.getAbout().setOnAction(event -> {
            AboutView aboutView = new AboutView();
            AboutPresenter aboutPresenter = new AboutPresenter(model, aboutView);
            Stage aboutStage = new Stage();
            aboutStage.initOwner(view.getScene().getWindow());
            aboutStage.setScene(new Scene(aboutView));
            aboutStage.showAndWait();

        });
        view.getOverview().setOnAction(event -> {
            ResultsView resultsView = new ResultsView();
            ResultsPresenter ResultsPresenter = new ResultsPresenter(model, resultsView);
            Stage resultsStage = new Stage();
            resultsStage.initOwner(view.getScene().getWindow());
            resultsStage.setScene(new Scene(resultsView));
            resultsStage.showAndWait();

        });

    }

    private void updateView() {

    }
    public void windowsHandler() {
        view.getScene().getWindow().setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) { handleCloseEvent(event); }});
    }

    private void handleCloseEvent(Event event){
        final Alert stopWindow = new Alert(Alert.AlertType.CONFIRMATION);
        stopWindow.setHeaderText("You're closing the application.");
        stopWindow.setContentText("Are you sure?");
        stopWindow.setTitle("WARNING!");
        stopWindow.getButtonTypes().clear();
        ButtonType noButton = new ButtonType("No");
        ButtonType yesButton = new ButtonType("Yes");
        stopWindow.getButtonTypes().addAll(yesButton, noButton);
        stopWindow.showAndWait();
        if (stopWindow.getResult() == null || stopWindow.getResult().equals(noButton)) {
            event.consume();
        } else {
            view.getScene().getWindow().hide();
        }
    }
    private void handleSQLException(SQLException ex){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("SQL error");
        alert.setHeaderText("Something is wrong with the database");
        alert.setContentText(ex.getMessage());
        alert.showAndWait();
    }

}

