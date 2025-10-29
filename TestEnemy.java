package main;

import java.awt.*;
import java.util.LinkedList;

public class TestEnemy extends SuperEntity {

    int hp = 100;
    int maxHP = 100;

    int moveDelay = 3;
    int count = 0;

    public TestEnemy(GamePanel gp) {
        this.gp = gp;

        this.speed = 1;

        area = new Rectangle((this.gp.game.gameWidth-50)/2, 200, 50, 50);
    }

    @Override
    public void update() {


        for (Projectile i : new LinkedList<>(gp.projectiles)) {
            if (i.area.intersects(this.area)) {
                hp -= i.damage;
                area.y--;
                gp.projectiles.remove(i);
            }
        }
    }

    public void drawHpBar(Graphics2D g2) {
        g2.setColor(Color.gray);
        Rectangle bar = new Rectangle(area.x, area.y-20, area.width, 10);
        g2.fill(bar);

        g2.setColor(Color.red);
        Rectangle health = new Rectangle(bar.x, bar.y, (int)((float)hp/maxHP * bar.width), 10);
        g2.fill(health);
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.setColor(Color.green);
        g2.fill(area);
        String health = this.hp +"";
        int strLen = g2.getFontMetrics().stringWidth(health);
        g2.setColor(Color.black);
        g2.drawString(health, area.x+(area.width-strLen)/2, area.y+30);
        drawHpBar(g2);

        if (gp.debugMode) {
            drawHitBox(g2);
        }
    }
}
