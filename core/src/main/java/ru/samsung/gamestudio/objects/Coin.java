package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameSettings;

public class Coin {
    private boolean active = false;
    private float height = 30;
    private float speed = 250f;
    private float width = 30;
    private float x;
    private float y = 0;
    private int value = 1;
    private Texture texture;

    public Coin(String path) {
        this.texture = new Texture(path);
        this.texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        this.x = GameSettings.SCREEN_WIDTH;
    }

    public void spawn(float yPos) {
        this.y = yPos;
        this.x = GameSettings.SCREEN_WIDTH;
        this.active = true;
    }

    public boolean isCollidingWith(Player player) {
        if (active) {
            return x < player.getX() + player.getWidth() &&
                    x + width > player.getX() &&
                    y < player.getY() + player.getHeight() &&
                    y + height > player.getY();
        }
        return false;
    }

    public void update(float delta) {
        if (this.active) {
            this.x -= this.speed * delta;
            if (this.x + this.width < 0) {
                this.active = false;
            }
        }
    }

    public void draw(SpriteBatch batch) {
        if (this.active) {
            batch.draw(this.texture, Math.round(this.x), Math.round(this.y), this.width, this.height);
        }
    }

    public int getValue() { return this.value; }
    public void setValue(int v) { this.value = v; }

    public boolean isActive() { return this.active; }
    public void setActive(boolean state) { this.active = state; }

    public float getX() { return this.x; }
    public float getY() { return this.y; }
    public float getWidth() { return this.width; }
    public float getHeight() { return this.height; }

    public void dispose() {
        if (this.texture != null) this.texture.dispose();
    }
}
