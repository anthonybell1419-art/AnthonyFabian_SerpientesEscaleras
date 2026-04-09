import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.animation.TranslateTransition;

import java.util.*;

public class GameController {
    
    private List<Player> players = new ArrayList<>();
    private int turn = 0;
    private Label status;
    private Pane board;

    public GameController(Pane board, Label status, int numPlayers){
        this.board = board;
        this.status = status;
        crearJugadores(numPlayers);
    }

    private void crearJugadores(int numPlayers){
        Color[] colores = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};

        for (int i = 0; i < numPlayers; i++){
            Circle ficha = new Circle(15, colores[i]);
            ficha.setTransLateX(20 + 1 *20);
            ficha.setTransLateY(560);
            board.getchildren().add(ficha);
            players.add(new Player(ficha));
        }
    }
    public void playTurn(int diceValue){

        Player p = players.get(turn);
        int newPosition = p.getPosition() + diceValue;

        if (newPosition > 100)
            return;

        movePlayer(p, newPosition);
        p.setPosition(newPosition);
        
        turn = (turn + 1) % players.size();
        status.setText("Turno Jugador" + (turn + 1));
    }

    private void movePlayer(Player p, int target){
        int size = 60;

        int row = (target - 1) / 10;
        int col = (target - 1) % 10;

        if (row % 2 == 1) col = 9 - col;

        double x = col * size + 10;
        double y = 600 - (row * size) - 10;

        p.getFicha().setTransLateX(x);
        p.getFicha().setTransLateY(y);
    }
}


