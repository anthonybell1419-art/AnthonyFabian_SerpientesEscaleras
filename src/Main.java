import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.File;

public class Main extends Application {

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

        //PANTALLA DEL JUEGO

        Pane root = new Pane();

        ImageView board = new ImageView(
            new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\descarga (2).jpg").toURI().toString())
        );
        board.setFitWidth(600);
        board.setFitHeight(600);

        Label status = new Label("Turno Jugador 1");
        status.setLayoutY(610);

        Button rollBtn = new Button("🎲 Tirar");
        rollBtn.setLayoutX(620);
        rollBtn.setLayoutY(120);

        root.getChildren().addAll(board, status, rollBtn);

        Scene gameScene = new Scene(root, 750, 650);

        startBtn.setOnAction(e -> stage.setScene(gameScene));

        GameController game = new GameController(root, status, jugadoresBox.getValue());

        stage.setScene(scene);
        stage.setTitle("Juego");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}