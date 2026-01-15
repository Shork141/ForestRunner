package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.Disposable;
import ru.samsung.gamestudio.GameResources;

public class SoundManager implements Disposable {
    private Music gameMusic;
    private Music menuMusic;
    private Sound coinSound;
    private Sound hitSound;

    private boolean musicEnabled;
    private boolean soundEnabled;
    private float musicVolume = 0.7f;
    private float soundVolume = 0.8f;

    public SoundManager() {
        this.musicEnabled = MemoryManager.loadIsMusicOn();
        this.soundEnabled = MemoryManager.loadIsSoundOn();

        this.gameMusic = Gdx.audio.newMusic(Gdx.files.internal(GameResources.GAME_MUSIC_PATH));
        this.menuMusic = Gdx.audio.newMusic(Gdx.files.internal(GameResources.MENU_MUSIC_PATH));

        setupMusic(this.gameMusic);
        setupMusic(this.menuMusic);

        this.coinSound = Gdx.audio.newSound(Gdx.files.internal(GameResources.COIN_SOUND_PATH));
        this.hitSound = Gdx.audio.newSound(Gdx.files.internal(GameResources.HIT_SOUND_PATH));
    }

    private void setupMusic(Music m) {
        m.setLooping(true);
        m.setVolume(this.musicVolume);
    }

    public void playMenuMusic() {
        if (!musicEnabled || menuMusic.isPlaying()) return;
        muteTracks();
        menuMusic.play();
    }

    public void playGameMusic() {
        if (!musicEnabled || gameMusic.isPlaying()) return;
        muteTracks();
        gameMusic.play();
    }

    public void muteTracks() {
        if (menuMusic.isPlaying()) menuMusic.stop();
        if (gameMusic.isPlaying()) gameMusic.stop();
    }

    public void pauseAllMusic() {
        if (menuMusic.isPlaying()) menuMusic.pause();
        if (gameMusic.isPlaying()) gameMusic.pause();
    }

    public void resumeAllMusic() {
        if (musicEnabled && gameMusic.getPosition() > 0) {
            gameMusic.play();
        }
    }

    public void playCoinSound() {
        if (soundEnabled) coinSound.play(soundVolume);
    }

    public void playHitSound() {
        if (soundEnabled) hitSound.play(soundVolume);
    }

    public boolean isMusicEnabled() {
        return this.musicEnabled;
    }

    public boolean isSoundEnabled() {
        return this.soundEnabled;
    }

    public void setMusicEnabled(boolean state) {
        this.musicEnabled = state;
        MemoryManager.saveMusicSettings(state);
        if (!state) {
            muteTracks();
        } else {
            playMenuMusic();
        }
    }

    public void setSoundEnabled(boolean state) {
        this.soundEnabled = state;
        MemoryManager.saveSoundSettings(state);
    }

    @Override
    public void dispose() {
        if (menuMusic != null) menuMusic.dispose();
        if (gameMusic != null) gameMusic.dispose();
        if (coinSound != null) coinSound.dispose();
        if (hitSound != null) hitSound.dispose();
    }
}
