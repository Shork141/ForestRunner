package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameResources;

public class Player {
    private final float gravity = -0.4f;
    private final float jumpImpulse = 10.0f;

    private float animationTime;
    private float height = 120;
    private float velocityY = 0;
    private float width = 80;
    private float x = 50;
    private float y;

    private int currentFrame;
    private Texture[] textures;

    public Player() {
        this.textures = new Texture[GameResources.PLAYER_FRAMES.length];
        int i = 0;
        while (i < textures.length) {
            this.textures[i] = new Texture(GameResources.PLAYER_FRAMES[i]);
            i++;
        }
        this.y = GameResources.PLAY_AREA_BOTTOM;
    }

    public void update(float delta) {
        this.velocityY += gravity;
        this.y += velocityY;

        handleBounds();
        animate(delta);
    }

    private void handleBounds() {
        if (this.y < GameResources.PLAY_AREA_BOTTOM) {
            this.y = GameResources.PLAY_AREA_BOTTOM;
            this.velocityY = 0;
        } else if (this.y > GameResources.PLAY_AREA_TOP - height) {
            this.y = GameResources.PLAY_AREA_TOP - height;
            this.velocityY = 0;
        }
    }

    private void animate(float delta) {
        this.animationTime += delta;
        if (this.animationTime > 0.1f) {
            this.currentFrame = (this.currentFrame + 1) % textures.length;
            this.animationTime = 0;
        }
    }

    public void jump() {
        this.velocityY = this.jumpImpulse;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(textures[currentFrame], x, y, width, height);
    }

    public void reset() {
        this.velocityY = 0;
        this.y = GameResources.PLAY_AREA_BOTTOM;
    }

    public float getX() { return this.x; }
    public float getY() { return this.y; }
    public float getWidth() { return this.width; }
    public float getHeight() { return this.height; }

    public void dispose() {
        for (Texture t : this.textures) {
            if (t != null) t.dispose();
        }
    }
}
