package be.kdg.portfolio.ex2.view;

import be.kdg.portfolio.ex2.model.ModelConverter;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;

public class ConverterPresenter {
    private final ModelConverter model;
    private final ConverterView view;

    public ConverterPresenter(ModelConverter model, ConverterView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getConvertButton().addEventHandler(ActionEvent.ACTION, event -> {
            try {
                int decValue = Integer.parseInt(view.getDecimalValue());
                setLabel(model.convertToNumericalSystem(view.getDecimalValue(), view.getNumericalSystem()));
            }
            catch (NumberFormatException exc) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Not a decimal value!!!");
                alert.setContentText("Not a decimal value!!!");
                alert.showAndWait();
            }
        });
        view.getSystemsBox().setOnAction(e -> {
            if (!view.getSystemsBox().isFocused()) return;
            setLabel("XXXXX");
        });


    }
    private void updateView() {}

    public void setLabel(String result) {view.getLabel().setText(result);}
}