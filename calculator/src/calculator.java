import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class calculator extends Application {

    private TextField display;
    private double num1 = 0;
    private String operator = "";
    private boolean start = true;

    @Override
    public void start(Stage stage) {
        display = new TextField();
        display.setPromptText("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 20; -fx-pref-height: 50;");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"0", ".", "=", "+"}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String text = buttons[row][col];
                Button button = new Button(text);
                button.setPrefSize(60, 60);
                button.setStyle("-fx-font-size: 18; -fx-background-radius: 10;");
                button.setOnAction(e -> handleButton(text));
                grid.add(button, col, row);
            }
        }

        VBox root = new VBox(15);
        root.getChildren().addAll(display, grid);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8f9fa, #dfe6e9);");

        Scene scene = new Scene(root, 300, 400);
        stage.setTitle("Basic Calculator");
        stage.setScene(scene);
        stage.show();
    }

    private void handleButton(String value) {
        if (value.matches("[0-9\\.]")) {
            if (start) {
                display.clear();
                start = false;
            }
            display.appendText(value);
        } else if (value.matches("[+\\-*/]")) {
            operator = value;
            num1 = Double.parseDouble(display.getText());
            display.clear();
        } else if (value.equals("=")) {
            double num2 = Double.parseDouble(display.getText());
            double result = calculate(num1, num2, operator);
            display.setText(String.valueOf(result));
            start = true;
        }
    }

    private double calculate(double a, double b, String op) {
        if (op.equals("+")) return a + b;
        else if (op.equals("-")) return a - b;
        else if (op.equals("*")) return a * b;
        else if (op.equals("/")) return (b == 0) ? 0 : a / b;
        else return 0;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
