package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.GameSettings;

public class ScoreView extends InteractiveView {
    private int score;
    private BitmapFont font;
    private TextView scoreTextView;

    public ScoreView() {
        super(0, 0);

        BitmapFont baseFont = new BitmapFont();
        baseFont.setColor(Color.WHITE);
        baseFont.getData().setScale(2.0f);
        this.font = baseFont;

        this.scoreTextView = new TextView(this.font, 0, 0, "Score: 0");
        refreshLayout();
    }

    private void refreshLayout() {
        this.scoreTextView.x = GameSettings.SCREEN_WIDTH - this.scoreTextView.width - 20;
        this.scoreTextView.y = GameSettings.SCREEN_HEIGHT - 50;
    }

    public void setScore(int score) {
        this.score = score;
        this.scoreTextView.setText("Score: " + score);
        refreshLayout();
    }

    @Override
    public void onTouch(float tx, float ty) {
    }

    @Override
    protected void drawContent(SpriteBatch batch) {
        if (scoreTextView != null) {
            scoreTextView.draw(batch);
        }
    }

    @Override
    public void dispose() {
        if (font != null) font.dispose();
        if (scoreTextView != null) scoreTextView.dispose();
    }
}
