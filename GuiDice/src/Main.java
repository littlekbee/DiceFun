import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font; 
import javafx.geometry.Pos; 
import javafx.scene.control.Button;

public class Main extends Application {
    final static int WIDTH = 640;
    final static int HEIGHT = 480;

    Die die = new Die();

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Label title = new Label("Die Holder");
        Font bigFont = new Font("Arial",50);
        title.setFont(bigFont);

        VBox root = new VBox(20); //20 pixels between nodes
        root.setAlignment(Pos.CENTER);

        Button btnRoll = new Button("Roll Die");
        btnRoll.setFont(bigFont);

        Label result = new Label("Result");
        result.setFont(bigFont);
        Label lblValue = new Label();
        lblValue.setFont(bigFont);

        btnRoll.setOnAction(e->{
            die.roll();
            int value = die.getValue();
            lblValue.setText(String.valueOf(value));
        });

        // add the nodes to the layout
        root.getChildren().add(title);
        root.getChildren().addAll(btnRoll, result, lblValue);
        Scene scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}