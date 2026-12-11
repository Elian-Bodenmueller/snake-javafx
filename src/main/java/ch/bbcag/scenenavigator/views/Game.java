package ch.bbcag.scenenavigator.views;

import ch.bbcag.scenenavigator.common.Navigator;
import ch.bbcag.snake.Collisions;
import ch.bbcag.snake.Direction;
import ch.bbcag.snake.Snake;
import ch.bbcag.snake.Food;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Screen;
import javafx.util.Duration;

public class Game extends Scene {

    private static final double HEIGHT = getScreenHeight() / 1.5;

    public static final int GRID_SIZE = 20;
    private static final double SLOT_SIZE = HEIGHT / GRID_SIZE;

    private Navigator navigator;

    private Snake snake = new Snake();
    private Food food;

    private Canvas canvas = new Canvas(HEIGHT, HEIGHT);
    private GraphicsContext gc = canvas.getGraphicsContext2D();

    private Timeline timeline;
    private static final int msBetweenMovement = 500;

    private Collisions collision = new Collisions();

    private int score = 0;
    private int highScore = 0;
    private boolean gameOver = false;

    public Game(Navigator navigator) {
        super(new Group(), HEIGHT, HEIGHT);

        this.navigator = navigator;

        Group rootNode = (Group) getRoot();
        rootNode.getChildren().add(canvas);

        // Create the starting body parts
        snake.addBodyPart();
        snake.addBodyPart();

        // Generate the first food
        food = new Food(snake);

        draw();

        setOnKeyPressed(event -> {

            if (gameOver) {
                if (event.getCode() == KeyCode.SPACE) {
                    restartGame();
                }
                return;
            }

            switch (event.getCode()) {
                case UP -> snake.setDirection(Direction.UP);
                case DOWN -> snake.setDirection(Direction.DOWN);
                case LEFT -> snake.setDirection(Direction.LEFT);
                case RIGHT -> snake.setDirection(Direction.RIGHT);
            }
        });

        timeline = new Timeline(
                new KeyFrame(
                        Duration.millis(msBetweenMovement),
                        event -> update()
                )
        );

        timeline.setCycleCount(Timeline.INDEFINITE);

        windowProperty().addListener(
                (observable, oldWindow, newWindow) -> {

                    if (newWindow != null && !gameOver) {
                        timeline.play();
                    } else {
                        timeline.stop();
                    }
                }
        );
    }

    private void update() {

        snake.move();

        // End the game if the snake collides
        if (collision.collided(snake, GRID_SIZE)) {
            endGame();
            return;
        }

        // Collect food and generate new food
        if (food.collect()) {
            score++;

            if (score > highScore) {
                highScore = score;
            }

            food = new Food(snake);
        }

        draw();

        // Stop if no valid food position remains
        if (!food.isAvailable()) {
            endGame();
        }
    }

    private void endGame() {
        timeline.stop();
        gameOver = true;

        // Darken the game background
        gc.setFill(Color.rgb(0, 0, 0, 0.7));
        gc.fillRect(0, 0, HEIGHT, HEIGHT);

        // Display the game over message
        gc.setFill(Color.WHITE);
        gc.setTextAlign(TextAlignment.CENTER);

        gc.setFont(Font.font(40));
        gc.fillText("Game Over!", HEIGHT / 2, HEIGHT / 2 - 60);

        gc.setFont(Font.font(24));
        gc.fillText("Score: " + score, HEIGHT / 2, HEIGHT / 2);
        gc.fillText("High Score: " + highScore, HEIGHT / 2, HEIGHT / 2 + 35);

        gc.setFont(Font.font(18));
        gc.fillText("Press SPACE to restart", HEIGHT / 2, HEIGHT / 2 + 90);
    }

    private void restartGame() {

        snake = new Snake();

        snake.addBodyPart();
        snake.addBodyPart();

        food = new Food(snake);

        // Reset the score but keep the high score
        score = 0;
        gameOver = false;

        draw();

        timeline.playFromStart();
    }

    private void draw() {

        gc.clearRect(0, 0, HEIGHT, HEIGHT);

        // Draw the snake head
        gc.setFill(Color.GREEN);

        gc.fillRect(
                snake.getX() * SLOT_SIZE,
                snake.getY() * SLOT_SIZE,
                SLOT_SIZE,
                SLOT_SIZE
        );

        // Draw the body parts
        for (Snake.BodyPart part : snake.getBodyParts()) {
            gc.fillRect(
                    part.getX() * SLOT_SIZE,
                    part.getY() * SLOT_SIZE,
                    SLOT_SIZE,
                    SLOT_SIZE
            );
        }

        // Draw the food
        if (food.isAvailable()) {

            gc.setFill(Color.RED);

            gc.fillRect(
                    food.getX() * SLOT_SIZE,
                    food.getY() * SLOT_SIZE,
                    SLOT_SIZE,
                    SLOT_SIZE
            );
        }

        drawScore();
    }

    private void drawScore() {
        gc.setFill(Color.BLACK);
        gc.setFont(Font.font(20));
        gc.setTextAlign(TextAlignment.LEFT);

        gc.fillText("Score: " + score, 15, 30);
        gc.fillText("High Score: " + highScore, 15, 55);
    }

    private static int getScreenHeight() {
        return (int) Screen.getPrimary().getBounds().getHeight();
    }

    public Snake getGameSnake() {
        return this.snake;
    }
}