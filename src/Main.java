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
        new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\logo.png").toURI().toString())
    );
    fondo.setFitWidth(700);
    fondo.setFitHeight(650);

    VBox menu = new VBox(20);
    menu.setAlignment(Pos.CENTER);

    ComboBox<Integer> jugadoresBox = new ComboBox<>();
    jugadoresBox.getItems().addAll(2, 3, 4);
    jugadoresBox.setValue(2);

    Button startBtn = new Button("Jugar");

    menu.getChildren().addAll(jugadoresBox, startBtn);

    menuRoot.getChildren().addAll(fondo, menu);

    Scene menuScene = new Scene(menuRoot, 700, 650);
        
        //TABLERO
        BorderPane root = new BorderPane();

        Pane gamePane = new Pane();

        ImageView board = new ImageView(
            new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\descarga (2).jpg").toURI().toString())
        );

        board.setFitWidth(600);
        board.setFitHeight(600);

        gamePane.getChildren().add(board);

        root.setCenter(gamePane);

        ImageView diceView = new ImageView(
            new Image(new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\dragon_ball_1.png").toURI().toString())
        );

        diceView.setFitWidth(100);
        diceView.setFitHeight(100);

        Button rollBtn = new Button("🎲 Tirar");

        VBox panel = new VBox(15);
        panel.setPrefWidth(150);
        panel.setStyle("-fx-background-color: #222; -fx-padding: 10;");

        Label titulo = new Label("🎮 Juego");
        titulo.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");

        Label status = new Label("Turno Jugador 1");
        status.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

        panel.getChildren().addAll(titulo, status, diceView, rollBtn);

        root.setRight(panel);

        HBox bottom = new HBox();
        bottom.setPrefHeight(40);
        bottom.setStyle("-fx-background-color: #222; -fx-alignment: center;");

        Label info = new Label("Bienvenido al juego");
        info.setStyle("-fx-text-fill: white;");

        bottom.getChildren().add(info);

        root.setBottom(bottom);

        Scene gameScene = new Scene(root, 750, 650);

        startBtn.setOnAction(e -> {

            int numPlayers = jugadoresBox.getValue();

            GameController game = new GameController(gamePane, status, numPlayers);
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