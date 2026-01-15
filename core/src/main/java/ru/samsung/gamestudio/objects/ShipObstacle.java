package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameSettings;

public class ShipObstacle {
    private boolean active = false;
    private float baseSpeed = 250f;
    private float height = 40;
    private float speed;
    private float speedMultiplier = 1.0f;
    private float width = 60;
    private float x;
    private float y;
    private Texture texture;

    public ShipObstacle(String path) {
        this.texture = new Texture(path);
        this.texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        this.speed = baseSpeed;
        this.x = GameSettings.SCREEN_WIDTH;
    }

    public void setSpeedMultiplier(float m) {
        this.speedMultiplier = m;
        this.speed = this.baseSpeed * this.speedMultiplier;
    }

    public boolean isCollidingWith(Player player) {
        if (!this.active) return false;

        boolean overlapX = this.x < player.getX() + player.getWidth() && this.x + this.width > player.getX();
        boolean overlapY = this.y < player.getY() + player.getHeight() && this.y + this.height > player.getY();

        return overlapX && overlapY;
    }

    public void spawn(float yPos) {
        this.x = GameSettings.SCREEN_WIDTH;
        this.y = yPos;
        this.active = true;
    }

    public void update(float delta) {
        if (this.active) {
            this.x -= (this.baseSpeed * this.speedMultiplier) * delta;

            if (this.x + this.width < 0) {
                this.active = false;
            }
        }
    }

    public void draw(SpriteBatch batch) {
        if (this.active) {
            batch.draw(this.texture, (float)Math.floor(this.x), (float)Math.floor(this.y), this.width, this.height);
        }
    }

    public boolean isActive() { return this.active; }
    public void setActive(boolean state) { this.active = state; }

    public float getX() { return this.x; }
    public float getY() { return this.y; }
    public float getWidth() { return this.width; }
    public float getHeight() { return this.height; }
    public float getSpeedMultiplier() { return this.speedMultiplier; }

    public void dispose() {
        if (this.texture != null) {
            this.texture.dispose();
        }
    }
}
