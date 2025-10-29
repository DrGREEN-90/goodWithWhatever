package main;

import java.awt.*;

public class Game {

    GamePanel gp;

    int gameWidth;






    public Game(GamePanel gp) {
        this.gp = gp;
        gameWidth = (gp.screenWidth *2)/3;
    }



    public void update() {

    }

    public void draw(Graphics2D g2) {
        g2.setColor(Color.WHITE);

        g2.fillRect(0, 0, gameWidth, gp.screenHeight);

    }


}
