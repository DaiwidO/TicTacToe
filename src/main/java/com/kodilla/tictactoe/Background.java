package com.kodilla.tictactoe;

import javafx.scene.image.Image;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;

public class Background {

    private Image imageback = new Image(getClass().getResource("/Background1.jpg").toExternalForm());

    BackgroundSize backgroundSize = new BackgroundSize(100, 100, true, true, true, false);
    BackgroundImage backgroundImage = new BackgroundImage(imageback, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, backgroundSize);
    javafx.scene.layout.Background background = new javafx.scene.layout.Background(backgroundImage);

    public javafx.scene.layout.Background getBackground() {
        return background;
    }
}
