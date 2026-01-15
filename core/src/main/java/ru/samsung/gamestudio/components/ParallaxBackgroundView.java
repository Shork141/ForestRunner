package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameResources;
import ru.samsung.gamestudio.GameSettings;

public class ParallaxBackgroundView extends BackgroundView {

    private float[] layerPositions;
    private float[] layerSpeeds;
    private Texture[] textures;
    private int baseSpeed = 2;

    public ParallaxBackgroundView() {
        this(GameResources.BACKGROUND_LAYERS, GameResources.LAYER_SPEEDS);
    }

    public ParallaxBackgroundView(String[] texturePaths, float[] speeds) {
        super();
        int count = texturePaths.length;
        this.textures = new Texture[count];
        this.layerPositions = new float[count];
        this.layerSpeeds = speeds.clone();

        for (int i = 0; i < count; i++) {
            this.textures[i] = new Texture(texturePaths[i]);
            this.layerPositions[i] = 0;
        }
    }

    @Override
    public void draw(SpriteBatch batch) {
        for (int i = 0; i < textures.length; i++) {
            batch.draw(textures[i], layerPositions[i], 0, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);

            float pos2 = layerPositions[i] + GameSettings.SCREEN_WIDTH;
            if (pos2 > 0) {
                batch.draw(textures[i], pos2, 0, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
            }

            float pos3 = layerPositions[i] - GameSettings.SCREEN_WIDTH;
            if (pos3 < GameSettings.SCREEN_WIDTH) {
                batch.draw(textures[i], pos3, 0, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
            }
        }
    }

    public void move(float delta) {
        for (int i = 0; i < layerPositions.length; i++) {
            this.layerPositions[i] -= this.baseSpeed * this.layerSpeeds[i];

            if (this.layerPositions[i] <= -GameSettings.SCREEN_WIDTH) {
                this.layerPositions[i] += GameSettings.SCREEN_WIDTH * 2;
            }
        }
    }

    @Override
    public void dispose() {
        for (Texture t : textures) {
            if (t != null) t.dispose();
        }
    }
}
