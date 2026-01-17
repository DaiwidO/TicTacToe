package com.kodilla.tictactoe.symbols;

import javafx.scene.image.Image;

public class X implements Symbol {

    private final Image image = new Image(getClass().getResource("/x.png").toExternalForm());

    @Override
    public Image getImage() {
        return image;
    }

    @Override
    public char getChar() {
        return 'X';
    }
}