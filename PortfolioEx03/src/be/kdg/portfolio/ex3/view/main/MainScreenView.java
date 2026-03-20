package be.kdg.portfolio.ex3.view.main;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

public class MainScreenView extends BorderPane {

    private ImageView numberTens;
    private ImageView numberUnit;
    private Spinner spinnerFieldMax;
    private Spinner spinnerFieldMin;
    private Button btnGenerate;
    private MenuBar menuBar;
    private MenuItem menuItem;
    private MenuItem menuItem2;
    private MenuItem menuItem3;


    public MainScreenView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes() {
        numberTens = new ImageView(new Image("/images/number0.JPG"));
        numberTens.prefWidth(100);
        numberTens.prefHeight(200);
        numberUnit = new ImageView(new Image("/images/number0.JPG"));
        numberUnit.prefWidth(100);
        numberUnit.prefHeight(200);
        btnGenerate = new Button("Generate");
        spinnerFieldMax = new Spinner<Integer> (1,99,6);
        spinnerFieldMin = new Spinner<Integer> (0,98,1);
        menuItem = new MenuItem("About");
        menuItem2 = new MenuItem("Exit");
        menuItem3 = new MenuItem("Overview Results");
    }

    private void layoutNodes() {
        btnGenerate.setPrefWidth(80);
        Menu helpMenu = new Menu("Help", null, menuItem, menuItem2);
        Menu resultsMenu = new Menu("Results", null, menuItem3);
        menuBar = new MenuBar(helpMenu, resultsMenu);
        this.setTop(menuBar);
        Label minLabel = new Label("Min:");
        Label maxLabel = new Label("Max:");
        GridPane playfield = new GridPane();
        playfield.setPadding(new Insets(10));
        playfield.setHgap(10);
        playfield.setVgap(10);
        playfield.add(minLabel, 3, 2);
        playfield.add(spinnerFieldMin, 3, 3);
        playfield.add(maxLabel, 4, 2);
        playfield.add(spinnerFieldMax, 4, 3);
        playfield.add(btnGenerate, 3, 4, 2, 1);
        GridPane.setHalignment(btnGenerate, HPos.CENTER);
        playfield.add(numberTens, 3, 1);
        playfield.add(numberUnit, 4, 1);

        this.setCenter(playfield);
    }
    ImageView getNumberTens() { return this.numberTens; }
    ImageView getNumberUnit() { return this.numberUnit; }
    Spinner getSpinnerMin () { return this.spinnerFieldMin;}
    Spinner getSpinnerMax () { return this.spinnerFieldMax;}
    Button getBtnGenerate() { return btnGenerate; }
    MenuItem getAbout() { return menuItem; }
    MenuItem getExit() { return menuItem2; }
    MenuItem getOverview() { return menuItem3; }


}