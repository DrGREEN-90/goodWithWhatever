package main;

import java.awt.*;

public abstract class SuperEntity {
    Rectangle area;

    GamePanel gp;

    int speed;

    public abstract void update();

    public abstract void draw(Graphics2D g2);

    public void drawHitBox(Graphics2D g2) {
        g2.setColor(Color.BLACK);
        g2.draw(area);
    }

}
