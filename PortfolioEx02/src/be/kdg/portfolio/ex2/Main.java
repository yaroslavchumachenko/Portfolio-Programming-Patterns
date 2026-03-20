package be.kdg.portfolio.ex2;

import be.kdg.portfolio.ex2.model.ModelConverter;
import be.kdg.portfolio.ex2.view.ConverterPresenter;
import be.kdg.portfolio.ex2.view.ConverterView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args){launch(args);}

    @Override
    public void start(Stage primaryStage) {
        ModelConverter model = new ModelConverter();
        ConverterView view = new ConverterView();
        primaryStage.setScene(new Scene(view));
        new ConverterPresenter(model, view);
        primaryStage.setTitle("Converter");
        primaryStage.show();
    }
}
