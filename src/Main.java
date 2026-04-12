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
    
         //MENU
    StackPane menuRoot = new StackPane();

    ImageView fondo = new ImageView(
        new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\descarga (9).jpg").toURI().toString())
    );
    fondo.setFitWidth(700);
    fondo.setFitHeight(650);

    VBox menu = new VBox(20);
    menu.setAlignment(Pos.CENTER);

    Label title = new Label("🐍 Serpientes y Escaleras");
    title.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");

    ComboBox<Integer> jugadoresBox = new ComboBox<>();
    jugadoresBox.getItems().addAll(2, 3, 4);
    jugadoresBox.setValue(2);

    Button startBtn = new Button("Jugar");

    menu.getChildren().addAll(title, jugadoresBox, startBtn);

    menuRoot.getChildren().addAll(fondo, menu);

    Scene menuScene = new Scene(menuRoot, 700, 650);
        
        //TABLERO
        Pane root = new Pane();

        ImageView board = new ImageView(
            new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\descarga (2).jpg").toURI().toASCIIString())
        );

        board.setFitWidth(600);
        board.setFitHeight(600);

        Label status = new Label("Turno Jugador 1");
        status.setLayoutY(610);

        ImageView diceView = new ImageView(
            new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\dragon_ball_1.png").toURI().toString())
        );
        diceView.setFitWidth(80);
        diceView.setFitHeight(80);
        diceView.setLayoutX(620);

        Button rollBtn = new Button("🎲 Tirar");
        rollBtn.setLayoutX(620);
        rollBtn.setLayoutY(120);

        root.getChildren().addAll(board, status, diceView, rollBtn);

        Scene gameScene = new Scene(root, 750, 650);

        startBtn.setOnAction(e -> {

            int numPlayers = jugadoresBox.getValue();

            GameController game = new GameController(root, status, numPlayers);
            Dice dice = new Dice(diceView);

            rollBtn.setOnAction(ev -> {
                dice.roll(result -> game.playTurn(result));
            });

            stage.setScene(gameScene);
        });

        stage.setTitle("Serpientes y Escaleras");
        stage.setScene(menuScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}