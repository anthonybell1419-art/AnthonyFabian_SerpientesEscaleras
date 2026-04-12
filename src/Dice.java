import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.io.File;
import java.util.Random;
import java.util.function.Consumer;

public class Dice {

    private ImageView diceView;
    private Random rand = new Random();

    public Dice(ImageView diceView) {
        this.diceView = diceView;
    }

    public void roll(Consumer<Integer> onFinish) {

        Timeline timeline = new Timeline();

        for (int i = 0; i < 15; i++) {
            timeline.getKeyFrames().add(
                new KeyFrame(Duration.millis(i * 80), e -> {
                    int num = rand.nextInt(6) + 1;
                    String path = new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\dragon_ball_" + num + ".png").toURI().toString();
                    diceView.setImage(new Image(path));
                })
            );
        }

        int finalResult = rand.nextInt(6) + 1;

        timeline.setOnFinished(e -> {
            String path = new File("C:\\Users\\empir\\OneDrive\\Escritorio\\SerpientesEscaleras\\SerpientesEscaleras\\src\\image\\dragon_ball_" + finalResult + ".png").toURI().toString();
            diceView.setImage(new Image(path));
            onFinish.accept(finalResult);
        });

        timeline.play();
    }
}