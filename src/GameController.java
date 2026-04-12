import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.util.*;

public class GameController {

    private List<Player> players = new ArrayList<>();
    private int turn = 0;

    private Label status;
    private Pane board;

    private Map<Integer, Integer> snakesLadders = new HashMap<>();

    public GameController(Pane board, Label status, int numPlayers) {
        this.board = board;
        this.status = status;

        crearJugadores(numPlayers);
        crearMapa();
    }

    private void crearJugadores(int n) {
        Color[] colores = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};

        for (int i = 0; i < n; i++) {
            Circle ficha = new Circle(10, colores[i]);
            ficha.setTranslateX(20 + i * 15);
            ficha.setTranslateY(560);

            board.getChildren().add(ficha);
            players.add(new Player(ficha));
        }
    }

    private void crearMapa() {
        // ESCALERAS
        snakesLadders.put(1, 38);
        snakesLadders.put(4, 14);
        snakesLadders.put(9, 31);
        snakesLadders.put(21, 42);
        snakesLadders.put(28, 84);
        snakesLadders.put(36, 44);
        snakesLadders.put(51, 67);
        snakesLadders.put(71, 91);
        snakesLadders.put(80, 100);

        // SERPIENTES
        snakesLadders.put(16, 6);
        snakesLadders.put(47, 26);
        snakesLadders.put(49, 11);
        snakesLadders.put(56, 53);
        snakesLadders.put(62, 19);
        snakesLadders.put(64, 60);
        snakesLadders.put(87, 24);
        snakesLadders.put(93, 73);
        snakesLadders.put(95, 75);
        snakesLadders.put(98, 78);
    }

    public void playTurn(int diceValue) {

        Player p = players.get(turn);
        int newPos = p.getPosition() + diceValue;

        if (newPos > 100) return;

        moveStepByStep(p, p.getPosition(), newPos, () -> {

            if (snakesLadders.containsKey(newPos)) {
                int destino = snakesLadders.get(newPos);
                movePlayer(p, destino);
                p.setPosition(destino);
            } else {
                p.setPosition(newPos);
            }

            if (p.getPosition() == 100) {
                status.setText("🏆 Jugador " + (turn + 1) + " ganó!");
                return;
            }

            turn = (turn + 1) % players.size();
            status.setText("Turno Jugador " + (turn + 1));
        });
    }

    private void moveStepByStep(Player player, int start, int end, Runnable onFinish) {

        if (start >= end) {
            if (onFinish != null) onFinish.run();
            return;
        }

        int next = start + 1;

        movePlayer(player, next);
        player.setPosition(next);

        PauseTransition pause = new PauseTransition(Duration.millis(200));
        pause.setOnFinished(e -> moveStepByStep(player, next, end, onFinish));
        pause.play();
    }

    private void movePlayer(Player player, int target) {

        int size = 60;

        int row = (target - 1) / 10;
        int col = (target - 1) % 10;

        if (row % 2 == 1) col = 9 - col;

        double x = col * size + 10;
        double y = 600 - (row * size) - 10;

        TranslateTransition tt = new TranslateTransition(Duration.millis(200), player.getFicha());

        tt.setByX(x - player.getFicha().getTranslateX());
        tt.setByY(y - player.getFicha().getTranslateY());

        tt.play();
    }
}