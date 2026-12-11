# Snake (Java / JavaFX)

The classic Snake game, built in Java with JavaFX during my first apprenticeship year
at the Berufsbildungscenter (BBC) Bern, December 2026.

I wrote the game code myself: scene navigation, snake movement and growth,
food spawning, collision detection, score, high score and restart. The project brief
(`projektantrag.md`, in German) was written together with a classmate.

## Features

- Start screen with Play / Exit
- Arrow keys to steer, the body follows the head
- Food spawns randomly, never inside the snake and at least 7 fields away from the head
- Game over when hitting the wall or your own body
- Score and high score (kept while the program runs)
- SPACE restarts a round without reopening the program

## Run it

Requires a JDK (21 or newer). Gradle downloads JavaFX automatically.

```
./gradlew run        # macOS / Linux
gradlew.bat run      # Windows
```

## Structure

```
src/main/java/ch/bbcag/
  App.java                     entry point, registers the scenes
  scenenavigator/common/       Navigator + SceneType (switching between scenes)
  scenenavigator/views/        Start screen and Game scene (loop, drawing, input)
  snake/                       Snake, Food, Collisions, Direction (game logic)
```

## Known limitations

- The snake can still be turned straight back into itself (planned as US-014).
- The high score is not saved between program starts.
- No sound and no speed increase yet (optional goals in the brief).
