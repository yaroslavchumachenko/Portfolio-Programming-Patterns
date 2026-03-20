package be.kdg.portfolio.ex1.view.trafficlightscreen;

import be.kdg.portfolio.ex1.model.TrafficLightColor;
import be.kdg.portfolio.ex1.model.TrafficLightOperations;
import be.kdg.portfolio.ex1.view.showdata.ShowDataPresenter;
import be.kdg.portfolio.ex1.view.showdata.ShowDataView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Duration;

public class TrafficLightPresenter {
    private final TrafficLightOperations model;
    private final TrafficLightView view;
    private Timeline flashTimeline;

    public TrafficLightPresenter(
            TrafficLightOperations model, TrafficLightView view) {
        flashTimeline = new Timeline(
                new KeyFrame(Duration.seconds (0.5), e -> {
                    if (view.getMiddleCircle().getFill()==Color.ORANGE) {
                        view.getMiddleCircle().setFill(Color.BLACK);
                    } else {
                        view.getMiddleCircle().setFill(Color.ORANGE);}
                }));
        flashTimeline.setCycleCount(Timeline.INDEFINITE);
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }
    private void addEventHandlers() {
        view.getChangeTrafficLightButton().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if(model.isTrafficLightOn()){
                    model.trafficLightNextColor();
                    updateView();
                }

            }
        });
        view.getFlashButton().setOnAction(actionEvent -> {
            if(!model.isTrafficLightFlashing() && model.isTrafficLightOn()){
                model.switchTrafficLightFlashingOn();
                view.getFlashButton().setText("No flashing");
                flashTimeline.play();
                updateView();
            } else if (model.isTrafficLightFlashing() && model.isTrafficLightOn()) {
                model.switchTrafficLightFlashingOff();
                view.getFlashButton().setText("Flashing");
                view.getMiddleCircle().setFill(Color.BLACK);
                flashTimeline.stop();
                updateView();
            }
        });


        view.getStartRadioButton().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if (!model.isTrafficLightOn()) {
                    model.switchTrafficLightOn();
                    view.getFlashButton().setDisable(false);
                }
                updateView();
            }});
        view.getStopRadioButton().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if (model.isTrafficLightOn()) {
                    model.switchTrafficLightOff();
                    model.switchTrafficLightFlashingOff();
                    view.getFlashButton().setDisable(true);
                    view.getFlashButton().setText("Flashing");
                    flashTimeline.stop();
                }
                updateView();

            }});
        view.getshowDataItem().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                ShowDataView showdataView = new ShowDataView();
                ShowDataPresenter showdataPresenter = new ShowDataPresenter(model, showdataView);
                Stage showdataStage = new Stage();
                showdataStage.initOwner(view.getScene().getWindow());
                showdataStage.initModality(Modality.APPLICATION_MODAL);
                Scene scene = new Scene(showdataView);
                showdataStage.setScene(scene);
                showdataStage.setTitle("Duration data of Traffic Light");
                showdataStage.setX(view.getScene().getWindow().getX() + 20);
                showdataStage.setY(view.getScene().getWindow().getY() + 20);
                showdataStage.getScene().getWindow().setHeight(350);
                showdataStage.getScene().getWindow().setWidth(350);
                showdataStage.showAndWait();
            }});
        view.getExitItem().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                handleCloseEvent(event);
            }
        });
    }

    private void updateView() {

        view.getTopCircle().setFill(Color.BLACK);
        view.getMiddleCircle().setFill(Color.BLACK);
        view.getBottomCircle().setFill(Color.BLACK);

        if (model.isTrafficLightOn() && !model.isTrafficLightFlashing()) {
            if (model.isTrafficLightRed()) {
                view.getTopCircle().setFill(Color.RED);
            } else if (model.isTrafficLightYellow()) {
                view.getMiddleCircle().setFill(Color.YELLOW);
            } else if (model.isTrafficLightGreen()) {
                view.getBottomCircle().setFill(Color.GREEN);
            }
        }
        else if (model.isTrafficLightOn() && model.isTrafficLightFlashing()) {
            view.getMiddleCircle().setFill(Color.ORANGE);
        }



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

}


