package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameResources;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.objects.ShipObstacle;
import ru.samsung.gamestudio.objects.Player;

import java.util.ArrayList;
import java.util.List;

public class ObstacleManager {
    private List<ShipObstacle> obstacles = new ArrayList<>();
    private String[] shipTextures;
    private float currentSpawnMultiplier = 1.0f;
    private float currentSpeedMultiplier = 1.0f;
    private float gameTime = 0f;
    private float maxSpawnInterval = 2.5f;
    private float minSpawnInterval = 1.2f;
    private float spawnInterval;
    private float spawnTimer = 0;
    private int score = 0;

    public ObstacleManager() {
        this.shipTextures = GameResources.SHIP_TEXTURES;
        this.spawnInterval = maxSpawnInterval;

        int shipCount = 12;
        for (int i = 0; i < shipCount; i++) {
            this.obstacles.add(new ShipObstacle(this.shipTextures[i % this.shipTextures.length]));
        }
    }

    public void draw(SpriteBatch batch) {
        for (int i = 0; i < obstacles.size(); i++) {
            obstacles.get(i).draw(batch);
        }
    }

    public void update(float delta, Player player) {
        this.gameTime += delta;
        this.spawnTimer += delta;

        applyDifficultyScaling();

        if (this.spawnTimer >= this.spawnInterval) {
            createObstacle();
            this.spawnTimer = 0;
            float base = Math.max(minSpawnInterval, maxSpawnInterval - (score * 0.01f));
            this.spawnInterval = base / currentSpawnMultiplier;
        }

        for (ShipObstacle obs : obstacles) {
            obs.update(delta);
        }

        this.score += (int) (delta * 10);
    }

    private void createObstacle() {
        ShipObstacle target = null;
        for (ShipObstacle s : obstacles) {
            if (!s.isActive()) {
                target = s;
                break;
            }
        }

        if (target != null) {
            float playHeight = GameResources.PLAY_AREA_TOP - GameResources.PLAY_AREA_BOTTOM;
            float yPos = GameResources.PLAY_AREA_BOTTOM + (float) (Math.random() * (playHeight - target.getHeight()));
            target.spawn(yPos);
            target.setSpeedMultiplier(this.currentSpeedMultiplier);
        }
    }

    private void applyDifficultyScaling() {
        if (this.gameTime >= GameSettings.ACCELERATION_START_TIME) {
            float progress = (this.gameTime - GameSettings.ACCELERATION_START_TIME) / GameSettings.ACCELERATION_DURATION;
            if (progress > 1.0f) progress = 1.0f;

            float curve = progress * progress;

            this.currentSpeedMultiplier = 1.0f + (GameSettings.MAX_SPEED_MULTIPLIER - 1.0f) * curve;
            this.currentSpawnMultiplier = 1.0f + (GameSettings.MAX_SPAWN_MULTIPLIER - 1.0f) * curve;

            for (ShipObstacle s : obstacles) {
                if (s.isActive()) s.setSpeedMultiplier(this.currentSpeedMultiplier);
            }
        } else {
            this.currentSpeedMultiplier = 1.0f;
            this.currentSpawnMultiplier = 1.0f;
        }
    }

    public boolean checkCollisions(Player player) {
        for (ShipObstacle s : obstacles) {
            if (s.isActive() && s.isCollidingWith(player)) return true;
        }
        return false;
    }

    public void reset() {
        this.score = 0;
        this.gameTime = 0f;
        this.spawnTimer = 0;
        this.spawnInterval = maxSpawnInterval;
        this.currentSpeedMultiplier = 1.0f;
        this.currentSpawnMultiplier = 1.0f;
        for (ShipObstacle s : obstacles) s.setActive(false);
    }

    public float getGameTime() { return this.gameTime; }
    public float getCurrentSpeedMultiplier() { return this.currentSpeedMultiplier; }
    public float getCurrentSpawnMultiplier() { return this.currentSpawnMultiplier; }

    public void dispose() {
        for (ShipObstacle s : obstacles) s.dispose();
    }
}
