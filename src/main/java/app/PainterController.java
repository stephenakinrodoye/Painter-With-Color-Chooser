package app;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class PainterController {

    @FXML private Canvas canvas;
    @FXML private Slider sizeSlider;
    @FXML private Label sizeLabel;
    @FXML private Rectangle colorSwatch;
    @FXML private Button chooseColorBtn;
    @FXML private Button clearBtn;

    // Brush state
    private Color brushColor = Color.BLACK; // instance variable updated by Color Chooser
    private double brushSize = 8.0;

    @FXML
    public void initialize() {
        sizeSlider.setMin(1);
        sizeSlider.setMax(40);
        sizeSlider.setValue(brushSize);
        sizeLabel.setText(String.format("%.0f", brushSize));
        colorSwatch.setWidth(36);
        colorSwatch.setHeight(24);
        colorSwatch.setFill(brushColor);

        sizeSlider.valueProperty().addListener((obs, oldV, newV) -> {
            brushSize = newV.doubleValue();
            sizeLabel.setText(String.format("%.0f", brushSize));
        });

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        canvas.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> drawDot(e.getX(), e.getY()));
        canvas.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> drawDot(e.getX(), e.getY()));
    }

    private void drawDot(double x, double y) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(brushColor);
        double r = brushSize / 2.0;
        gc.fillOval(x - r, y - r, brushSize, brushSize);
    }

    @FXML
    private void onChooseColor() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ColorChooser.fxml"));
            Parent root = loader.load();
            ColorChooserController controller = loader.getController();

            // start with current brush color
            controller.setInitialColor(brushColor);

            // modal dialog
            Stage dialog = new Stage();
            dialog.initModality(Modality.APPLICATION_MODAL);
            Window owner = canvas.getScene() != null ? canvas.getScene().getWindow() : null;
            if (owner != null) dialog.initOwner(owner);
            dialog.setTitle("Choose Brush Color");
            dialog.setScene(new Scene(root));
            dialog.setResizable(false);

            dialog.showAndWait();

            // read result
            Color chosen = controller.getSelectedColor();
            if (chosen != null) {
                brushColor = chosen;            // ✅ set brushColor instance variable
                colorSwatch.setFill(brushColor); // ✅ update color swatch displayed to the user
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void onClear() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }
}
