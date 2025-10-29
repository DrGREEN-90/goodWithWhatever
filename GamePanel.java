package main;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class GamePanel extends JPanel implements Runnable {

    public final int screenWidth = 16 * 60;
    public final int screenHeight = 9 * 60;

    final int FPS = 60;

    boolean debugMode = false;

    //Thread!! (what's a thread i just know that i need it)
    //something to do with synchronization or whatever, but we use it to have a runnable game loop
    Thread gameThread;

    //our game!!! (yoo epico) //game sort of handles background stuff and logic eventually idk
    Game game = new Game(this);

    KeyHandler keyH = new KeyHandler(this);

    //Entities
    Player player = new Player(this, keyH);
    LinkedList<Projectile> projectiles = new LinkedList<>();
    TestEnemy enemy = new TestEnemy(this);


    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.GRAY);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }


    @Override
    public void run() {
        double drawInterval = (double) 1000000000 /FPS; //0.016666 sec
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += currentTime - lastTime;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
                drawCount++;
            }
            if(timer >= 1000000000) {
                //System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update() {
        game.update();
        player.update();
        enemy.update();

        for (Projectile i : new LinkedList<>(projectiles)) {
            i.update();
        }
    }
    public void paintComponent(Graphics g) { //draw order matters!
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        game.draw(g2);
        player.draw(g2);
        enemy.draw(g2);


        for (Projectile i : projectiles) {
            i.draw(g2);
        }


    }
}
