package be.kdg.portfolio.ex3.view.results;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

public class ResultsView extends BorderPane {
    TextArea results;

    public ResultsView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes(){
        results = new TextArea();
        results.setEditable(false);
        results.setWrapText(true);

    }
    private void layoutNodes(){
        this.setCenter(results);

    }
    TextArea getResults() {return results;}
}
