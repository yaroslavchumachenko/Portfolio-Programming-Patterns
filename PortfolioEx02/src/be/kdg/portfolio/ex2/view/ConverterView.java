package be.kdg.portfolio.ex2.view;

import be.kdg.portfolio.ex2.model.ModelConverter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Box;

public class ConverterView extends BorderPane {
    private TextField decimalValue;
    private Label convertedValue;
    private ComboBox<ModelConverter.NumericalSystems> numericalSystems;
    private Button convertButton;
    private Label decimalValueLabel;
    final private ObservableList<ModelConverter.NumericalSystems> observableList = FXCollections.observableArrayList(ModelConverter.NumericalSystems.values());;

    public ConverterView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        setPrefHeight(200);
        setPrefWidth(400);
        decimalValue = new TextField();
        numericalSystems = new ComboBox<>();
        numericalSystems.setItems(observableList);
        convertedValue = new Label("XXXXX");
        convertButton = new Button ("Convert");
        decimalValueLabel = new Label("Decimal Value: ");
    }

    private void layoutNodes() {
        HBox myBox = new HBox(20,decimalValueLabel, decimalValue);
        HBox middleBox = new HBox(20, numericalSystems, convertedValue);
        HBox bottomBox = new HBox(0, convertButton);
        bottomBox.setAlignment(Pos.BOTTOM_CENTER);
        myBox.setAlignment(Pos.TOP_CENTER);
        middleBox.setAlignment(Pos.CENTER);
        VBox vbox = new VBox(20, myBox, middleBox, bottomBox);
        setCenter(vbox);
        vbox.setAlignment(Pos.CENTER);
    }
    Button getConvertButton() {return convertButton;}
    String getLabelText() {return convertedValue.getText();}
    Label getLabel() {return convertedValue;}
    String getDecimalValue() {return decimalValue.getText();}
    ComboBox<ModelConverter.NumericalSystems> getSystemsBox() {return numericalSystems;}
    ModelConverter.NumericalSystems getNumericalSystem() {return numericalSystems.getValue();}


}
