package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Disposable;

public class View implements Disposable {

    public float height;
    public float width;
    public float y;
    public float x;

    public View(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public View(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isHit(float tx, float ty) {
        if (tx >= this.x && tx <= this.x + this.width) {
            return ty >= this.y && ty <= this.y + this.height;
        }
        return false;
    }

    @Override
    public void dispose() {
    }

    public void draw(SpriteBatch batch) {
    }
}
