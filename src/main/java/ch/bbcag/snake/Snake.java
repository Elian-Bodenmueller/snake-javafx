package ch.bbcag.snake;

// Stores the snake's body, handles movement and growth.

import java.util.ArrayList;
import java.util.List;

public class Snake {

    private int x = 15; // Position on the grid
    private int y = 15; // Position on the grid

    private BodyPart previousTail;

    public static class BodyPart {
        private int x;
        private int y;

        public BodyPart(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private List<BodyPart> bodyParts = new ArrayList<>();

    public void addBodyPart() {
        if (bodyParts.isEmpty()) {
            switch (direction) {
                case UP -> bodyParts.add(new BodyPart(x, y + 1));
                case DOWN -> bodyParts.add(new BodyPart(x, y - 1));
                case LEFT -> bodyParts.add(new BodyPart(x + 1, y));
                case RIGHT -> bodyParts.add(new BodyPart(x - 1, y));
            }
        } else {
            BodyPart lastPart = bodyParts.get(bodyParts.size() - 1);

            int previousX = x;
            int previousY = y;

            if (bodyParts.size() > 1) {
                BodyPart previousPart = bodyParts.get(bodyParts.size() - 2);

                previousX = previousPart.getX();
                previousY = previousPart.getY();
            }

            int newX = lastPart.getX() + (lastPart.getX() - previousX);
            int newY = lastPart.getY() + (lastPart.getY() - previousY);

            bodyParts.add(new BodyPart(newX, newY));
        }
    }

    private Direction direction = Direction.LEFT;

    public void move() {

        // Remember the tail position before moving
        if (bodyParts.isEmpty()) {
            previousTail = new BodyPart(x, y);
        } else {
            BodyPart tail = bodyParts.get(bodyParts.size() - 1);

            previousTail = new BodyPart(tail.getX(), tail.getY());
        }

        // Move the body parts from tail to head
        for (int i = bodyParts.size() - 1; i > 0; i--) {
            bodyParts.get(i).x = bodyParts.get(i - 1).x;
            bodyParts.get(i).y = bodyParts.get(i - 1).y;
        }

        // Move the first body part
        if (!bodyParts.isEmpty()) {
            bodyParts.get(0).x = x;
            bodyParts.get(0).y = y;
        }

        // Move the head
        switch (direction) {
            case UP -> y--;
            case DOWN -> y++;
            case LEFT -> x--;
            case RIGHT -> x++;
        }
    }

    public void grow() {
        if (previousTail != null) {
            bodyParts.add(previousTail);
            previousTail = null;
        }
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public List<BodyPart> getBodyParts() {
        return bodyParts;
    }
}