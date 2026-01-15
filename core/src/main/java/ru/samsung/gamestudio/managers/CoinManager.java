package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameResources;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.objects.Coin;
import ru.samsung.gamestudio.objects.Player;

import java.util.ArrayList;
import java.util.List;

public class CoinManager {
    private List<Coin> coins = new ArrayList<>();
    private SoundManager soundManager;
    private String[] coinTextures;
    private float spawnInterval;
    private float spawnTimer = 0;
    private float maxSpawnInterval = 3.0f;
    private float minSpawnInterval = 2.0f;
    private int totalCoinsCollected = 0;

    public CoinManager(SoundManager soundManager) {
        this.soundManager = soundManager;
        this.coinTextures = GameResources.COIN_TEXTURES;
        this.spawnInterval = maxSpawnInterval;

        int poolSize = 10;
        for (int i = 0; i < poolSize; i++) {
            this.coins.add(new Coin(this.coinTextures[i % this.coinTextures.length]));
        }
    }

    public int getTotalCoinsCollected() {
        return this.totalCoinsCollected;
    }

    public void draw(SpriteBatch batch) {
        for (Coin c : this.coins) {
            c.draw(batch);
        }
    }

    public void update(float delta, Player player) {
        this.spawnTimer += delta;

        if (this.spawnTimer >= this.spawnInterval) {
            generateCoin();
            this.spawnTimer = 0;
            this.spawnInterval = minSpawnInterval + (float) (Math.random() * (maxSpawnInterval - minSpawnInterval));
        }

        for (int i = 0; i < coins.size(); i++) {
            coins.get(i).update(delta);
        }

        processCollisions(player);
    }

    private void generateCoin() {
        Coin availableCoin = null;
        for (Coin c : coins) {
            if (!c.isActive()) {
                availableCoin = c;
                break;
            }
        }

        if (availableCoin != null) {
            float areaHeight = GameResources.PLAY_AREA_TOP - GameResources.PLAY_AREA_BOTTOM;
            float yPos = GameResources.PLAY_AREA_BOTTOM + (float) (Math.random() * (areaHeight - availableCoin.getHeight()));
            availableCoin.spawn(yPos);
        }
    }

    private void processCollisions(Player player) {
        for (Coin c : coins) {
            if (c.isActive() && c.isCollidingWith(player)) {
                c.setActive(false);
                this.totalCoinsCollected += c.getValue();
                if (this.soundManager != null) {
                    this.soundManager.playCoinSound();
                }
            }
        }
    }

    public int getActiveCoinsCount() {
        int activeCount = 0;
        for (Coin c : coins) {
            if (c.isActive()) activeCount++;
        }
        return activeCount;
    }

    public void reset() {
        this.totalCoinsCollected = 0;
        this.spawnTimer = 0;
        this.spawnInterval = maxSpawnInterval;
        for (Coin c : coins) {
            c.setActive(false);
        }
    }

    public void dispose() {
        for (Coin c : coins) {
            c.dispose();
        }
    }
}
