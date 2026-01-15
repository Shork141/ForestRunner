package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class InteractiveView extends View {
    protected boolean isEnabled = true;
    protected boolean isVisible = true;

    public InteractiveView(float x, float y) {
        super(x, y);
    }

    public InteractiveView(float x, float y, float width, float height) {
        super(x, y, width, height);
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public void setEnabled(boolean enabled) {
        this.isEnabled = enabled;
    }

    public boolean isHit(float tx, float ty) {
        if (isEnabled && isVisible) {
            return tx >= x && tx <= x + width && ty >= y && ty <= y + height;
        }
        return false;
    }

    @Override
    public void draw(SpriteBatch batch) {
        if (this.isVisible) drawContent(batch);
    }

    public abstract void onTouch(float tx, float ty);

    protected abstract void drawContent(SpriteBatch batch);
}
