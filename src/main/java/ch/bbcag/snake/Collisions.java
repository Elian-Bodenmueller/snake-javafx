package ch.bbcag.snake;

public class Collisions {

    public boolean collided(Snake snake, int GRID_SIZE) {

        int xHeadPos = snake.getX();
        int yHeadPos = snake.getY();

        // Check if the snake's head is outside the grid
        if (xHeadPos < 0 || xHeadPos >= GRID_SIZE
                || yHeadPos < 0 || yHeadPos >= GRID_SIZE) {

            System.out.println("Outside of game");
            return true;
        }

        // Check if the snakes head touches a body part
        for (Snake.BodyPart bodyPart : snake.getBodyParts()) {
            if (xHeadPos == bodyPart.getX()
                    && yHeadPos == bodyPart.getY()) {

                System.out.println("Touched itself");
                return true;
            }
        }

        return false;
    }
}