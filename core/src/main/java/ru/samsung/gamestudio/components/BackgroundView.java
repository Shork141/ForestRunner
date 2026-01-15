package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class BackgroundView extends View {
    protected int baseSpeed = 2;

    public BackgroundView() {
        super(0, 0);
    }

    public int getSpeed() {
        return this.baseSpeed;
    }

    public void setSpeed(int speed) {
        this.baseSpeed = speed;
    }

    public abstract void move(float delta);
}
