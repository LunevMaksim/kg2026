package ru.vsu.cs.kg26.g72.lunevmaksim.demo1.objects;

import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Drawable;
import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Positionable;
import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Updatable;

import java.awt.*;
import java.util.Random;

public class SmokeParticleX implements Drawable, Updatable {
    private Positionable start;
    private final Color color;
    private double x = 0, y = 0, size, alpha;
    private static final Random random = new Random();
    private double t;
    private double vx, vy, startX, startY;

    // Основной конструктор с выбором цвета
    public SmokeParticleX(Positionable pos, double size, double alpha, Color color) {
        this.start = pos;
        this.size = size;
        this.alpha = alpha;
        this.color = color;
        this.startX = pos.getX();
        this.startY = pos.getY();
        vx = Math.random() * 2;
        vy = Math.random() * 3;
    }


    @Override
    public void update() {
        y -= vy;
        x += vx + Math.sin(t*5) * 3;
        size += 0.4;
        alpha -= 1.8;

        t += 0.01;
    }

    public boolean isDead() {
        return  t >= 1;
    }

    @Override
    public void draw(Graphics2D g) {
        if (isDead()) {
            return;
        }
        int a = (int) Math.max(0, Math.min(255, alpha));
        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), a));
        g.fillOval((int) (startX + x), (int) (startY + y), (int) size, (int) size);
    }
}