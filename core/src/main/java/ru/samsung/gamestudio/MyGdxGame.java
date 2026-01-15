package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import ru.samsung.gamestudio.managers.SoundManager;
import ru.samsung.gamestudio.screens.MainMenuScreen;
import ru.samsung.gamestudio.screens.GameScreen;

public class MyGdxGame extends Game {
    public OrthographicCamera camera;
    public GameScreen gameScreen;
    public SoundManager soundManager;
    public Vector3 touch;

    @Override
    public void create() {
        this.touch = new Vector3();
        this.soundManager = new SoundManager();

        setupCamera();

        this.setScreen(new MainMenuScreen(this));
    }

    private void setupCamera() {
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
        this.camera.update();
    }

    @Override
    public void dispose() {
        super.dispose();
        if (soundManager != null) soundManager.dispose();
        if (gameScreen != null) gameScreen.dispose();
    }
}
