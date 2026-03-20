package be.kdg.portfolio.ex04.view.flagscreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Box;

public class FlagScreenView extends BorderPane {
    RadioButton horizontal;
    RadioButton vertical;
    Button generateButton;
    Button endButton;
    public FlagScreenView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes() {
        horizontal = new RadioButton("Horizontal banners");
        vertical = new RadioButton("Vertical banners");
    }
    private void layoutNodes() {
        Label title = new Label("Create a new 3 color Flag");
        title.setStyle("-fx-font-size: 18;");
        title.setPadding(new Insets(10));
        Label info = new Label("Make a choice:");
        ToggleGroup typeOfFlag = new ToggleGroup();
        horizontal.setToggleGroup(typeOfFlag);
        vertical.setToggleGroup(typeOfFlag);
        generateButton = new Button ("Generate Flag");
        endButton = new Button ("End Program");
        HBox hBox = new HBox(10);
        hBox.getChildren().addAll(generateButton, endButton);
        HBox mainHBox = new HBox(10);
        VBox radioBox = new VBox(10);
        radioBox.getChildren().addAll(horizontal, vertical);
        mainHBox.getChildren().addAll(info, radioBox);
        this.setTop(title);
        this.setBottom(hBox);
        this.setCenter(mainHBox);
        setAlignment(title, Pos.CENTER);
        setAlignment(info, Pos.CENTER_LEFT);
        setAlignment(hBox, Pos.CENTER);
        hBox.setAlignment(Pos.CENTER);
        mainHBox.setAlignment(Pos.CENTER);
        setPadding(new Insets(20));
        setMargin(mainHBox, new Insets(20,20,20,20));

    }
    RadioButton getHorizontal (){
        return this.horizontal;
    }
    RadioButton getVertical(){
        return vertical;
    }
    Button getGenerateButton (){
        return generateButton;
    }
    Button getEndButton (){
        return endButton;
    }
}
