package be.kdg.portfolio.ex04.view.flagscreen;

import be.kdg.portfolio.ex04.model.FlagType;
import be.kdg.portfolio.ex04.model.ModelWorldOfColors;
import be.kdg.portfolio.ex04.view.randomcolorsscreen.RandomColorsScreenPresenter;
import be.kdg.portfolio.ex04.view.randomcolorsscreen.RandomColorsScreenView;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class FlagScreenPresenter {
    private final ModelWorldOfColors model;
    private final FlagScreenView view;

    public FlagScreenPresenter(
            ModelWorldOfColors model, FlagScreenView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getGenerateButton().setOnMouseClicked(e -> {
            if (view.getVertical().isSelected()) {
                model.setFlagType(FlagType.VERTICAL);
                RandomColorsScreenView randomView = new RandomColorsScreenView();
                RandomColorsScreenPresenter randomPresenter = new RandomColorsScreenPresenter(model, randomView);
                Stage randomStage = new Stage();
                randomStage.initOwner(view.getScene().getWindow());
                randomStage.setScene(new Scene(randomView));
                randomStage.showAndWait();
            } else if (view.getHorizontal().isSelected()) {
                model.setFlagType(FlagType.HORIZONTAL);
                RandomColorsScreenView randomView = new RandomColorsScreenView();
                RandomColorsScreenPresenter randomPresenter = new RandomColorsScreenPresenter(model, randomView);
                Stage randomStage = new Stage();
                randomStage.initOwner(view.getScene().getWindow());
                randomStage.setScene(new Scene(randomView));
                randomStage.showAndWait();
            }
            else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Please select a valid flag type");
                alert.showAndWait();
            }
        });
        view.getEndButton().setOnMouseClicked(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information");
            alert.setHeaderText("The flag you made has following characteristics: ");
            alert.setContentText(model.toString());
            alert.showAndWait();
            view.getScene().getWindow().hide();
        });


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


    private void updateView() {

    }
}

