package be.kdg.portfolio.ex1.view.trafficlightscreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;

public class TrafficLightView extends BorderPane {
    // private Node attributes (controls)
    private Circle topCircle;
    private Circle middleCircle;
    private Circle bottomCircle;
    private RadioButton startRadioButton;
    private RadioButton stopRadioButton;
    private Button changeTrafficLightButton;
    private ToggleButton flashButton;
    private MenuItem exitMI;
    private MenuItem showDataMI;
    public TrafficLightView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        topCircle = new Circle(25);
        middleCircle = new Circle(25);
        bottomCircle = new Circle(25);
        //topCircle.setFill(Color.RED);
        startRadioButton = new RadioButton("ON");
        stopRadioButton = new RadioButton("OFF");
        exitMI = new MenuItem("Exit");
        showDataMI = new MenuItem("ShowData");
        changeTrafficLightButton = new Button("Change Traffic Light");
        flashButton = new ToggleButton("Flashing");
        flashButton.setDisable(true);
    }

    private void layoutNodes() {
        // package-private Getters
        // for controls used by Presenter
        VBox lights = new VBox();
        lights.setAlignment(Pos.CENTER);
        lights.getChildren().addAll(topCircle, middleCircle, bottomCircle);
        lights.setStyle("-fx-border-color: black; -fx-border-width: 2px;");
        this.setCenter(lights);
        BorderPane.setMargin(lights,new Insets(15));
        ToggleGroup onOff = new ToggleGroup();
        startRadioButton.setToggleGroup(onOff);
        stopRadioButton.setToggleGroup(onOff);
        onOff.selectToggle(stopRadioButton);
        VBox onOffRadioButtons = new VBox();
        onOffRadioButtons.getChildren().addAll(startRadioButton, stopRadioButton);
        this.setLeft(onOffRadioButtons);
        BorderPane.setMargin(onOffRadioButtons,new Insets(15));
        Menu mainMenu = new Menu("Help",null, showDataMI, exitMI);
        MenuBar menuBar = new MenuBar(mainMenu);
        setTop(menuBar);
        VBox trafficButtons = new VBox(10);
        trafficButtons.getChildren().addAll(changeTrafficLightButton, flashButton);
        trafficButtons.setAlignment(Pos.CENTER);
        this.setRight(trafficButtons);
        BorderPane.setMargin(trafficButtons,new Insets(15));
    }

    Circle getTopCircle () { return this.topCircle;}
    Circle getMiddleCircle () { return this.middleCircle;}
    Circle getBottomCircle () { return this.bottomCircle;}
    RadioButton getStartRadioButton () {return startRadioButton;}
    RadioButton getStopRadioButton() {return stopRadioButton;}
    MenuItem getExitItem() {return this.exitMI;}
    MenuItem getshowDataItem() {return this.showDataMI;}
    Button getChangeTrafficLightButton() {return this.changeTrafficLightButton;}
    ToggleButton getFlashButton() {return this.flashButton;}
}


