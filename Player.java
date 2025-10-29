package main;

import java.awt.*;

public class Player extends SuperEntity {

    KeyHandler keyH;

    int shootCoolDown = 20;
    int coolDownNum = 0;



    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        speed = 5;

        this.area = new Rectangle((gp.game.gameWidth-40)/2, gp.screenHeight-60, 40, 40);

    }


    @Override
    public void update() {


        if (coolDownNum < shootCoolDown) {
            coolDownNum++;
        }

        if (keyH.leftPressed) {
            area.x -= speed;
        } else if (keyH.rightPressed) {
            area.x += speed;
        }

        if (area.x < 0) {
            area.x = 0;
        }
        if (area.x+area.width > gp.game.gameWidth) {
            area.x = gp.game.gameWidth-area.width;
        }
    }

    @Override
    public void draw(Graphics2D g2) {

        g2.setColor(Color.RED);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


        g2.fillOval(area.x, area.y, area.width, area.height);

        g2.setColor(Color.darkGray);
        Rectangle turret = new Rectangle(area.x+(area.width - 8)/2, gp.player.area.y-15, 8, 16);

        g2.fill(turret);

        if (gp.debugMode) {
            drawHitBox(g2);
        }

    }
}
