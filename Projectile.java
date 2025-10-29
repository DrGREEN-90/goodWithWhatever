package main;

import java.awt.*;

public class Projectile extends SuperEntity {

    int damage = 4;


    public Projectile(GamePanel gp) {
        this.gp = gp;

        speed = 6;

        area = new Rectangle(gp.player.area.x+(gp.player.area.width - 10)/2, gp.player.area.y-19, 10, 10);
    }


    @Override
    public void update() {
        area.y -= speed;
        if (area.y+area.height < 0) {
            gp.projectiles.remove(this);
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(area.x, area.y, area.width, area.height);


        if (gp.debugMode) {
            drawHitBox(g2);
        }

    }
}
