package ru.vsu.cs.kg26.g72.lunevmaksim.demo1.objects;

import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Drawable;
import java.awt.*;

public class Path implements Drawable {
    private final int x;
    private final int y;
    private final Color color;

    public Path(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(color);
        int[] xPath = {x, x + 80, x + 130, x - 10};
        int[] yPath = {y, y, y + 175, y + 175};
        g.fillPolygon(xPath, yPath, 4);
    }
}