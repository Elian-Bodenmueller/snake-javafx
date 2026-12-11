
package ch.bbcag.scenenavigator.views;

import ch.bbcag.scenenavigator.common.Navigator;
import ch.bbcag.scenenavigator.common.SceneType;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;

public class Start extends Scene {

    private static double height = getScreenHeight() / 1.5;

    private Navigator navigator;
    private static VBox rootNode = new VBox(15);

    public Start(Navigator navigator) {
        super(rootNode, height, height);

        this.navigator = navigator;

        rootNode.setAlignment(Pos.CENTER);

        Label title = new Label("Snake");
        title.setStyle("-fx-font-size: 32px;");

        Button playButton = new Button("Play");
        Button exitButton = new Button("Exit");

        playButton.setPrefWidth(120);
        exitButton.setPrefWidth(120);

        playButton.setOnAction(event -> navigator.navigateTo(SceneType.GAME));
        // create the snake object
        exitButton.setOnAction(event -> Platform.exit());

        rootNode.getChildren().addAll(title, playButton, exitButton);
    }

    private static int getScreenHeight() {
        // int width = (int) Screen.getPrimary().getBounds().getWidth();
        int height = (int) Screen.getPrimary().getBounds().getHeight();

        return height;
    }
}