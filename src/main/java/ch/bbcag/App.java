package ch.bbcag;

import ch.bbcag.scenenavigator.common.Navigator;
import ch.bbcag.scenenavigator.common.SceneType;
import ch.bbcag.scenenavigator.views.Game;
import ch.bbcag.scenenavigator.views.Start;
import javafx.application.Application;
import javafx.stage.Stage;


public class App extends Application {

    @Override
    public void start(Stage primaryStage){
        Navigator navigator = new Navigator(primaryStage);
        navigator.registerScene(SceneType.START, new Start(navigator));
        navigator.registerScene(SceneType.GAME, new Game(navigator));
        navigator.navigateTo(SceneType.START);

    }

    public static void main(String[] args) {
        launch(args);
    }

}