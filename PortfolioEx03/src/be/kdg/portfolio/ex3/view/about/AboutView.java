package be.kdg.portfolio.ex3.view.about;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AboutView extends BorderPane {

    ImageView imageView;
    Button okButton;

    public AboutView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes(){
        imageView = new ImageView();
        imageView.setImage(new Image("/images/dice100.png"));
        okButton = new Button("Ok");
    }
    private void layoutNodes(){
        this.setCenter(imageView);
        this.setBottom(okButton);
        BorderPane.setAlignment(okButton,  Pos.BOTTOM_RIGHT);
        BorderPane.setMargin(imageView, new Insets(20));
        BorderPane.setMargin(okButton, new Insets(20));


    }

    Button getOkButton() {return okButton;}
}
