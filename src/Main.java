import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
//MENU
    @Override
    public void start(Stage stage) {

        VBox menu = new VBox(20);
        menu.setAlignment(Pos.CENTER);

        Label title = new Label("🐍 Serpientes y Escaleras");

        ComboBox<Integer> jugadoresBox = new ComboBox<>();
        jugadoresBox.getItems().addAll(2, 3, 4);
        jugadoresBox.setValue(2);

        Button startBtn = new Button("Jugar");

        menu.getChildren().addAll(title, jugadoresBox, startBtn);

        Scene scene = new Scene(menu, 700, 650);

        stage.setScene(scene);
        stage.setTitle("Juego");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}