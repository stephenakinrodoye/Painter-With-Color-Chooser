package app;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ColorChooserController {

    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;
    @FXML private Slider alphaSlider;

    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;
    @FXML private TextField alphaTextField;

    @FXML private Rectangle previewRect;
    @FXML private Button okBtn;
    @FXML private Button cancelBtn;

    private Color selectedColor = null;

    @FXML
    public void initialize() {
        redSlider.setMin(0);   redSlider.setMax(255);
        greenSlider.setMin(0); greenSlider.setMax(255);
        blueSlider.setMin(0);  blueSlider.setMax(255);
        alphaSlider.setMin(0); alphaSlider.setMax(1.0);
        alphaSlider.setBlockIncrement(0.01);

        redTextField.textProperty().bind(Bindings.format("%.0f", redSlider.valueProperty()));
        greenTextField.textProperty().bind(Bindings.format("%.0f", greenSlider.valueProperty()));
        blueTextField.textProperty().bind(Bindings.format("%.0f", blueSlider.valueProperty()));
        alphaTextField.textProperty().bind(Bindings.format("%.2f", alphaSlider.valueProperty()));

        previewRect.fillProperty().bind(Bindings.createObjectBinding(() ->
                        Color.rgb((int) redSlider.getValue(),
                                (int) greenSlider.getValue(),
                                (int) blueSlider.getValue(),
                                alphaSlider.getValue()),
                redSlider.valueProperty(),
                greenSlider.valueProperty(),
                blueSlider.valueProperty(),
                alphaSlider.valueProperty()));
    }

    public void setInitialColor(Color color) {
        if (color == null) return;
        redSlider.setValue(Math.round(color.getRed() * 255));
        greenSlider.setValue(Math.round(color.getGreen() * 255));
        blueSlider.setValue(Math.round(color.getBlue() * 255));
        alphaSlider.setValue(color.getOpacity());
    }

    public Color getSelectedColor() { return selectedColor; }

    @FXML
    private void onOk() {
        selectedColor = Color.rgb((int) redSlider.getValue(),
                (int) greenSlider.getValue(),
                (int) blueSlider.getValue(),
                alphaSlider.getValue());
        close();
    }

    @FXML
    private void onCancel() {
        selectedColor = null;
        close();
    }

    private void close() {
        Stage stage = (Stage) okBtn.getScene().getWindow();
        stage.close();
    }
}
