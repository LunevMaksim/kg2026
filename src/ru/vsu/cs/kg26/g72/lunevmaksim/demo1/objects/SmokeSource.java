package ru.vsu.cs.kg26.g72.lunevmaksim.demo1.objects;

import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Drawable;
import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Positionable;
import ru.vsu.cs.kg26.g72.lunevmaksim.demo1.models.Updatable;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SmokeSource implements Updatable, Drawable {
    private List<SmokeParticleX> smoke = new ArrayList<>();
    private Positionable pos;
    private final int N;

    public SmokeSource(Positionable p, int n) {
        pos = p;
        N = n;
    }
    private SmokeParticleX create(Positionable p) {
        return new SmokeParticleX(
                p,
                30,
                200,
                new Color(230, 230, 230)
        );
    }

    @Override
    public void draw(Graphics2D g) {
        for (SmokeParticleX sp : smoke)
            sp.draw(g);
    }

    @Override
    public void update() {
        List<SmokeParticleX> toRemove = new ArrayList<>();
        for (SmokeParticleX sp : smoke) {
            sp.update();
            if (sp.isDead()) {
                toRemove.add(sp);
            }
        }
        for (SmokeParticleX sp : toRemove) {
            smoke.remove(sp);
        }
        if (smoke.size() < N) {
            smoke.add(create(pos));
        }
    }
}
