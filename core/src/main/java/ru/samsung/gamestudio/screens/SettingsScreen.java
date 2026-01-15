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
import ru.samsung.gamestudio.managers.MemoryManager;

import java.util.ArrayList;

public class SettingsScreen implements Screen {
    private final MyGdxGame game;
    private final SpriteBatch batch;
    private final ParallaxBackgroundView bg;

    private BitmapFont fontHeader;
    private BitmapFont fontBtn;
    private BitmapFont fontList;

    private TextView labelTitle;
    private ButtonView btnBack;
    private ButtonView btnMusic;
    private ButtonView btnSound;
    private ButtonView btnToggleRecords;

    private TextView labelRecordsTitle;
    private TextView[] scoreLines;
    private boolean displayRecords = false;

    public SettingsScreen(MyGdxGame game) {
        this.game = game;
        this.batch = new SpriteBatch();
        this.bg = new ParallaxBackgroundView();

        prepareFonts();
        createUI();
        refreshStatus();
    }

    private void prepareFonts() {
        fontHeader = new BitmapFont();
        fontHeader.setColor(Color.WHITE);
        fontHeader.getData().setScale(3.0f);

        fontBtn = new BitmapFont();
        fontBtn.setColor(Color.WHITE);
        fontBtn.getData().setScale(1.8f);

        fontList = new BitmapFont();
        fontList.setColor(Color.WHITE);
        fontList.getData().setScale(2.0f);
    }

    private void createUI() {
        labelTitle = new TextView(fontHeader, 0, GameSettings.SCREEN_HEIGHT - 80, "Settings");
        labelTitle.x = (GameSettings.SCREEN_WIDTH - labelTitle.width) / 2;

        float midX = GameSettings.SCREEN_WIDTH / 2 - 150;
        btnMusic = new ButtonView("", midX, GameSettings.SCREEN_HEIGHT - 200, 300, 50, fontBtn);
        btnSound = new ButtonView("", midX, GameSettings.SCREEN_HEIGHT - 270, 300, 50, fontBtn);
        btnToggleRecords = new ButtonView("Records", midX, GameSettings.SCREEN_HEIGHT - 340, 300, 50, fontBtn);

        btnBack = new ButtonView("Back", GameSettings.SCREEN_WIDTH / 2 - 100, 50, 200, 50, fontBtn);

        buildScoreTable();
    }

    private void refreshStatus() {
        String mLabel = game.soundManager.isMusicEnabled() ? "ON" : "OFF";
        String sLabel = game.soundManager.isSoundEnabled() ? "ON" : "OFF";
        btnMusic.setText("Music: " + mLabel);
        btnSound.setText("Sound: " + sLabel);
    }

    private void buildScoreTable() {
        labelRecordsTitle = new TextView(fontList, 0, GameSettings.SCREEN_HEIGHT - 420, "Records:");
        labelRecordsTitle.x = (GameSettings.SCREEN_WIDTH - labelRecordsTitle.width) / 2;

        scoreLines = new TextView[5];
        ArrayList<Integer> data = MemoryManager.getTop5Records();

        for (int i = 0; i < 5; i++) {
            int val = data.get(i);
            String row = (i + 1) + ". " + (val > 0 ? val : "---");
            scoreLines[i] = new TextView(fontList, 0, GameSettings.SCREEN_HEIGHT - 460 - (i * 35), row);
            scoreLines[i].x = (GameSettings.SCREEN_WIDTH - scoreLines[i].width) / 2;
        }
    }

    @Override
    public void render(float delta) {
        bg.move(delta);
        if (Gdx.input.justTouched()) {
            Vector3 v = game.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            handleClicks(v.x, v.y);
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        game.camera.update();
        batch.setProjectionMatrix(game.camera.combined);

        batch.begin();
        bg.draw(batch);
        labelTitle.draw(batch);
        btnMusic.draw(batch);
        btnSound.draw(batch);
        btnToggleRecords.draw(batch);

        if (displayRecords) {
            labelRecordsTitle.draw(batch);
            for (TextView line : scoreLines) line.draw(batch);
        }

        btnBack.draw(batch);
        batch.end();
    }

    private void handleClicks(float x, float y) {
        if (btnBack.isHit(x, y)) {
            game.setScreen(new MainMenuScreen(game));
        } else if (btnMusic.isHit(x, y)) {
            game.soundManager.setMusicEnabled(!game.soundManager.isMusicEnabled());
            refreshStatus();
        } else if (btnSound.isHit(x, y)) {
            game.soundManager.setSoundEnabled(!game.soundManager.isSoundEnabled());
            refreshStatus();
        } else if (btnToggleRecords.isHit(x, y)) {
            displayRecords = !displayRecords;
            if (displayRecords) buildScoreTable();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        bg.dispose();
        fontHeader.dispose();
        fontBtn.dispose();
        fontList.dispose();
        labelTitle.dispose();
        btnBack.dispose();
        btnMusic.dispose();
        btnSound.dispose();
        btnToggleRecords.dispose();
        if (labelRecordsTitle != null) labelRecordsTitle.dispose();
        if (scoreLines != null) {
            for (TextView t : scoreLines) if (t != null) t.dispose();
        }
    }

    @Override public void show() { game.soundManager.playMenuMusic(); }
    @Override public void resize(int w, int h) { game.camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT); }
    @Override public void pause() { game.soundManager.pauseAllMusic(); }
    @Override public void resume() { game.soundManager.resumeAllMusic(); }
    @Override public void hide() {}
}
