package ru.vsu.cs.kg26.g72.lunevmaksim.demo1;

import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Drawable;
import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Updatable;
import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.objects.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DrawPanel extends JPanel {

    private final List<Drawable> drawables = new ArrayList<>();
    private final List<Updatable> updatables = new ArrayList<>();
    private House h;

    public DrawPanel() {
        initScene();

        // Главный таймер обновления кадров
        Timer timer = new Timer(33, e -> {
            for (Updatable u : updatables) {
                u.update();
            }
            repaint();
        });
        timer.start();
        this.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (h != null) {
                    h.setPosition(e.getX(), e.getY());
                }
            }
        });
    }

    private void initScene() {
        Random random = new Random();

        // Координаты дома
        int houseX = 25;
        int houseY = 525;

        addGameObject(new Sky(1200, 700, new Color(135, 206, 235)));
        addGameObject(new Sun(950, 80, 50, new Color(255, 223, 0)));
        addGameObject(new Ground(0, 650, 1200, 350, new Color(124, 252, 0)));
        addGameObject(new Path(houseX + 105, houseY + 300, new Color(210, 180, 140)));
        addGameObject(new House(houseX, houseY, new Color(255, 239, 213), new Color(178, 34, 34)));
        addGameObject(new Fence(0, 780, 450, new Color(222, 184, 135)));

        int houseTwoX = 800;
        int houseTwoY = 300;
        h = new House(houseTwoX, houseTwoY, new Color(255, 239, 213), new Color(178, 34, 34));
        addGameObject(h);

        addGameObject(new SmokeSource(h.getTube(), 100));

        // Птицы
        addGameObject(new Bird(100, 150, 2.5, 0.0, Color.BLACK));
        addGameObject(new Bird(150, 130, 2.7, 0.5, Color.DARK_GRAY));
        addGameObject(new Bird(220, 170, 2.3, 1.0, Color.BLACK));

        // Дым
        int chimneyY = houseY - 215;
        for (int i = 0; i < 6; i++) {
            addGameObject(new SmokeParticle(
                    houseX + 235,
                    chimneyY - i * 35,
                    chimneyY,
                    30 + i * 8,
                    200 - i * 30,
                    new Color(230, 230, 230)
            ));
        }
        // Облака
        addGameObject(new Cloud(100, 100, 1.0, 1.0));
        addGameObject(new Cloud(-300, 150, 0.8, 0.8));
        addGameObject(new Cloud(600, 80, 1.2, 1.2));

        // Деревья
        Color[] foliageColors = { new Color(34, 139, 34), new Color(46, 139, 87), new Color(60, 179, 113) };
        Color[] fruitColors = { Color.RED, new Color(255, 215, 0), new Color(255, 140, 0), new Color(147, 112, 219) };

        for (int i = 0; i < 3; i++) {
            int x = 480 + (i * 200) + random.nextInt(40);
            int y = 420 + random.nextInt(60);
            addGameObject(new Tree(x, y, foliageColors[random.nextInt(3)], fruitColors[random.nextInt(4)], 10));
        }

        // Кусты
        Color[] berryColors = { Color.RED, new Color(75, 0, 130), new Color(220, 20, 60) };
        for (int i = 0; i < 4; i++) {
            int x = 450 + random.nextInt(650);
            int y = 700 + random.nextInt(80);
            int size = 90 + random.nextInt(30);
            addGameObject(new Bush(x, y, size, foliageColors[random.nextInt(3)], berryColors[random.nextInt(3)]));
        }
    }

    private void addGameObject(Object object) {
        if (object instanceof Drawable) drawables.add((Drawable) object);
        if (object instanceof Updatable) updatables.add((Updatable) object);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Drawable d : drawables) {
            d.draw(g2d);
        }
    }
}