import javafx.scene.shape.Circle;

public class Player {
    private int position = 1;
    private Circle ficha;

    public Player(Circle ficha) {
        this.ficha = ficha;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public Circle getFicha() {
        return ficha;
    }
}