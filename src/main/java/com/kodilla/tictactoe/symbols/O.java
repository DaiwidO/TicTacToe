package com.kodilla.tictactoe.symbols;

import javafx.scene.image.Image;

public class O implements Symbol {

    private final Image image = new Image(getClass().getResource("/o.jpg").toExternalForm());

    @Override
    public Image getImage() {
        return image;
    }

    @Override
    public char getChar() {
        return 'O';
    }
}