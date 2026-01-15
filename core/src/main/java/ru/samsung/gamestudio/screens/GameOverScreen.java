package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.TextView;
import ru.samsung.gamestudio.managers.MemoryManager;

public class GameOverScreen implements Screen {

    private final MyGdxGame gameInstance;
    private final SpriteBatch batcher;
    private BitmapFont largeFont;
    private BitmapFont smallFont;
    private TextView labelGameOver;
    private TextView labelScore;
    private TextView labelTap;
    private int score;

    public GameOverScreen(MyGdxGame game, int finalScore) {
        this.gameInstance = game;
        this.score = finalScore;
        this.batcher = new SpriteBatch();

        MemoryManager.addNewScore(this.score);
        initUI();
    }

    private void initUI() {
        this.largeFont = new BitmapFont();
        this.largeFont.setColor(Color.WHITE);
        this.largeFont.getData().setScale(4.0f);

        this.smallFont = new BitmapFont();
        this.smallFont.setColor(Color.WHITE);
        this.smallFont.getData().setScale(2.0f);

        this.labelGameOver = new TextView(largeFont, 0, GameSettings.SCREEN_HEIGHT / 2 + 100, "GAME OVER");
        this.labelGameOver.x = (GameSettings.SCREEN_WIDTH - labelGameOver.width) / 2;

        this.labelScore = new TextView(smallFont, 0, GameSettings.SCREEN_HEIGHT / 2, "Score: " + score);
        this.labelScore.x = (GameSettings.SCREEN_WIDTH - labelScore.width) / 2;

        this.labelTap = new TextView(smallFont, 0, GameSettings.SCREEN_HEIGHT / 2 - 100, "Tap to continue");
        this.labelTap.x = (GameSettings.SCREEN_WIDTH - labelTap.width) / 2;
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched() || Gdx.input.isKeyJustPressed(62)) {
            gameInstance.setScreen(new MainMenuScreen(gameInstance));
        }

        ScreenUtils.clear(0.2f, 0.1f, 0.1f, 1f);

        batcher.setProjectionMatrix(gameInstance.camera.combined);
        batcher.begin();

        labelGameOver.draw(batcher);
        labelScore.draw(batcher);
        labelTap.draw(batcher);

        batcher.end();
    }

    @Override
    public void resize(int width, int height) {
        gameInstance.camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
    }

    @Override
    public void dispose() {
        if (batcher != null) batcher.dispose();
        if (largeFont != null) largeFont.dispose();
        if (smallFont != null) smallFont.dispose();
        if (labelGameOver != null) labelGameOver.dispose();
        if (labelScore != null) labelScore.dispose();
        if (labelTap != null) labelTap.dispose();
    }

    @Override
    public void show() {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}
}
