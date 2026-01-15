package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.ButtonView;
import ru.samsung.gamestudio.components.ParallaxBackgroundView;
import ru.samsung.gamestudio.components.TextView;

public class MainMenuScreen implements Screen {
    private final MyGdxGame game;
    private final SpriteBatch batch;
    private ParallaxBackgroundView bg;
    private BitmapFont fontLarge;
    private BitmapFont fontSmall;

    private TextView titleLabel;
    private ButtonView btnPlay;
    private ButtonView btnSettings;
    private ButtonView btnExit;

    public MainMenuScreen(MyGdxGame game) {
        this.game = game;
        this.batch = new SpriteBatch();
        this.bg = new ParallaxBackgroundView();

        setupAssets();
        alignInterface();
    }

    private void setupAssets() {
        this.fontLarge = new BitmapFont();
        this.fontLarge.setColor(Color.WHITE);
        this.fontLarge.getData().setScale(4.0f);

        this.fontSmall = new BitmapFont();
        this.fontSmall.setColor(Color.WHITE);
        this.fontSmall.getData().setScale(2.0f);

        this.titleLabel = new TextView(fontLarge, 0, GameSettings.SCREEN_HEIGHT - 190, "ForestRunner");
        this.btnPlay = new ButtonView("Start Game", GameSettings.SCREEN_WIDTH / 2 - 150, GameSettings.SCREEN_HEIGHT / 2 - 50, 300, 60, fontSmall);
        this.btnSettings = new ButtonView("Settings", GameSettings.SCREEN_WIDTH / 2 - 150, GameSettings.SCREEN_HEIGHT / 2 - 120, 300, 60, fontSmall);
        this.btnExit = new ButtonView("Exit", GameSettings.SCREEN_WIDTH / 2 - 150, GameSettings.SCREEN_HEIGHT / 2 - 190, 300, 60, fontSmall);
    }

    private void alignInterface() {
        float centerX = (GameSettings.SCREEN_WIDTH - titleLabel.width) / 2;
        titleLabel.x = Math.max(50, Math.min(centerX, GameSettings.SCREEN_WIDTH - titleLabel.width - 50));
    }

    @Override
    public void render(float delta) {
        bg.move(delta);

        if (Gdx.input.justTouched()) {
            game.touch = game.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            checkClick(game.touch.x, game.touch.y);
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        batch.setProjectionMatrix(game.camera.combined);

        batch.begin();
        bg.draw(batch);
        titleLabel.draw(batch);
        btnPlay.draw(batch);
        btnSettings.draw(batch);
        btnExit.draw(batch);
        batch.end();
    }

    private void checkClick(float tx, float ty) {
        if (btnPlay.isHit(tx, ty)) {
            game.gameScreen = new GameScreen(game);
            game.setScreen(game.gameScreen);
        } else if (btnSettings.isHit(tx, ty)) {
            game.setScreen(new SettingsScreen(game));
        } else if (btnExit.isHit(tx, ty)) {
            Gdx.app.exit();
        }
    }

    @Override
    public void show() {
        game.soundManager.playMenuMusic();
    }

    @Override
    public void resize(int width, int height) {
        game.camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
    }

    @Override
    public void dispose() {
        batch.dispose();
        bg.dispose();
        fontLarge.dispose();
        fontSmall.dispose();
        titleLabel.dispose();
        btnPlay.dispose();
        btnSettings.dispose();
        btnExit.dispose();
    }

    @Override public void pause() { game.soundManager.pauseAllMusic(); }
    @Override public void resume() { game.soundManager.resumeAllMusic(); }
    @Override public void hide() {}
}
