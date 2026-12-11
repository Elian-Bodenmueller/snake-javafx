package ch.bbcag.snake;

import ch.bbcag.scenenavigator.views.Game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Food {

    // -1 means that the food has no valid position
    private int x = -1;
    private int y = -1;

    // Minimum distance between the food and the snake's head
    private static final int awayFromHead = 7;
    private static final int GRID_SIZE = Game.GRID_SIZE;

    private final Snake snake;
    private final Random random = new Random();

    public Food(Snake snake) {
        this.snake = snake;
        spawnFood();
    }

    public void spawnFood() {

        // Stores all possible food positions as X and Y coordinates
        List<int[]> validPositions = new ArrayList<>();

        // Loop through every slot on the game grid
        for (int foodX = 0; foodX < GRID_SIZE; foodX++) {
            for (int foodY = 0; foodY < GRID_SIZE; foodY++) {

                // Calculate the horizontal and vertical distance
                // between the food position and the snake's head
                int distance =
                        Math.abs(foodX - snake.getX()) +
                                Math.abs(foodY - snake.getY());

                // Only accept positions far enough away from the head
                // that are not occupied by the snake
                if (distance >= awayFromHead
                        && !isOnSnake(foodX, foodY)) {

                    validPositions.add(new int[]{foodX, foodY});
                }
            }
        }

        // If no valid position exists, mark the food as unavailable
        if (validPositions.isEmpty()) {
            x = -1;
            y = -1;
            return;
        }

        // Select a random position from the list of valid positions
        int[] position = validPositions.get(
                random.nextInt(validPositions.size())
        );

        // Assign the selected coordinates to the food
        x = position[0];
        y = position[1];
    }

    private boolean isOnSnake(int x, int y) {

        // Check if the position is occupied by the snake's head
        if (snake.getX() == x && snake.getY() == y) {
            return true;
        }

        // Check if any body part occupies the position
        for (Snake.BodyPart part : snake.getBodyParts()) {
            if (part.getX() == x && part.getY() == y) {
                return true;
            }
        }

        return false;
    }

    public boolean collect() {

        // Check if the food exists and the head has reached it
        if (isAvailable()
                && snake.getX() == x
                && snake.getY() == y) {

            snake.addBodyPart();

            // Tell the game that the food was collected
            return true;
        }

        return false;
    }

    public boolean isAvailable() {
        // Food is unavailable if either coordinate is negative
        return x >= 0 && y >= 0;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}