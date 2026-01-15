package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameResources;
import ru.samsung.gamestudio.GameSettings;

public class FloorCeilingView extends BackgroundView {
    private Texture ceilingTexture;
    private Texture floorTexture;
    private float ceiling1X;
    private float ceiling2X;
    private float floor1X;
    private float floor2X;
    private int speed = 2;

    public FloorCeilingView() {
        super();
        this.floorTexture = new Texture(GameResources.FLOOR_TEXTURE);
        this.ceilingTexture = new Texture(GameResources.CEILING_TEXTURE);

        this.floor1X = 0;
        this.ceiling1X = 0;
        this.floor2X = GameSettings.SCREEN_WIDTH;
        this.ceiling2X = GameSettings.SCREEN_WIDTH;
    }

    @Override
    public void draw(SpriteBatch batch) {
        float ceilPos = GameSettings.SCREEN_HEIGHT - GameResources.CEILING_HEIGHT;

        batch.draw(floorTexture, floor1X, 0, GameSettings.SCREEN_WIDTH, GameResources.FLOOR_HEIGHT);
        batch.draw(floorTexture, floor2X, 0, GameSettings.SCREEN_WIDTH, GameResources.FLOOR_HEIGHT);

        batch.draw(ceilingTexture, ceiling1X, ceilPos, GameSettings.SCREEN_WIDTH, GameResources.CEILING_HEIGHT);
        batch.draw(ceilingTexture, ceiling2X, ceilPos, GameSettings.SCREEN_WIDTH, GameResources.CEILING_HEIGHT);
    }

    public void move(float delta) {
        this.floor1X -= speed;
        this.floor2X -= speed;
        this.ceiling1X -= speed;
        this.ceiling2X -= speed;

        if (this.floor1X <= -GameSettings.SCREEN_WIDTH) this.floor1X = GameSettings.SCREEN_WIDTH;
        if (this.floor2X <= -GameSettings.SCREEN_WIDTH) this.floor2X = GameSettings.SCREEN_WIDTH;
        if (this.ceiling1X <= -GameSettings.SCREEN_WIDTH) this.ceiling1X = GameSettings.SCREEN_WIDTH;
        if (this.ceiling2X <= -GameSettings.SCREEN_WIDTH) this.ceiling2X = GameSettings.SCREEN_WIDTH;
    }

    @Override
    public void dispose() {
        if (this.floorTexture != null) this.floorTexture.dispose();
        if (this.ceilingTexture != null) this.ceilingTexture.dispose();
    }
}
