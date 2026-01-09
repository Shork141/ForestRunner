package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameResources;

public class Player {
    private Texture[] textures;
    private int currentFrame;
    private float animationTime;

    private float x = 50;
    private float y;

    // 1. УМЕНЬШАЕМ МОДЕЛЬКУ (было 128х200)
    private float width = 80;
    private float height = 120;

    private float velocityY = 0;

    // 2. ДЕЛАЕМ ПАДЕНИЕ ПЛАВНЫМ
    // Чем ближе к нулю, тем медленнее падает. Было -0.8f
    private final float gravity = -0.4f;

    // Уменьшаем силу прыжка, чтобы он соответствовал новой гравитации. Было 18.0f
    private final float jumpImpulse = 10.0f;

    public Player() {
        textures = new Texture[GameResources.PLAYER_FRAMES.length];
        for (int i = 0; i < textures.length; i++) {
            textures[i] = new Texture(GameResources.PLAYER_FRAMES[i]);
        }
        y = GameResources.PLAY_AREA_BOTTOM;
    }

    public void jump() {
        velocityY = jumpImpulse;
    }

    public void update(float delta) {
        velocityY += gravity;
        y += velocityY;

        if (y < GameResources.PLAY_AREA_BOTTOM) {
            y = GameResources.PLAY_AREA_BOTTOM;
            velocityY = 0;
        }

        if (y > GameResources.PLAY_AREA_TOP - height) {
            y = GameResources.PLAY_AREA_TOP - height;
            velocityY = 0;
        }

        animationTime += delta;
        if (animationTime > 0.1f) {
            currentFrame = (currentFrame + 1) % textures.length;
            animationTime = 0;
        }
    }

    public void draw(SpriteBatch batch) {
        batch.draw(textures[currentFrame], x, y, width, height);
    }

    public void reset() {
        y = GameResources.PLAY_AREA_BOTTOM;
        velocityY = 0;
    }

    public void dispose() {
        for (Texture t : textures) t.dispose();
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
}
