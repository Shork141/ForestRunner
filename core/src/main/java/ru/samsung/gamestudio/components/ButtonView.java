package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ButtonView extends InteractiveView {

    Texture texture;
    BitmapFont bitmapFont;
    String text;
    float textX;
    float textY;

    public ButtonView(float x, float y, float width, float height, String texturePath) {
        super(x, y, width, height);
        this.texture = new Texture(texturePath);
    }

    public ButtonView(float x, float y, float width, float height, BitmapFont font, String texturePath, String text) {
        super(x, y, width, height);
        this.text = text;
        this.bitmapFont = font;
        this.texture = new Texture(texturePath);

        recalculateTextPosition();
    }

    public ButtonView(String text, float x, float y, float width, float height, BitmapFont font) {
        super(x, y, width, height);
        this.text = text;
        this.bitmapFont = font;

        Pixmap pix = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pix.setColor(0.2f, 0.2f, 0.2f, 0.8f);
        pix.fill();
        this.texture = new Texture(pix);
        pix.dispose();

        recalculateTextPosition();
    }

    private void recalculateTextPosition() {
        if (bitmapFont != null && text != null) {
            GlyphLayout layout = new GlyphLayout(bitmapFont, text);
            this.textX = this.x + (this.width - layout.width) / 2;
            this.textY = this.y + (this.height + layout.height) / 2;
        }
    }

    public void setText(String newText) {
        this.text = newText;
        recalculateTextPosition();
    }

    @Override
    public void onTouch(float tx, float ty) {
    }

    @Override
    protected void drawContent(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
        if (bitmapFont != null) {
            bitmapFont.draw(batch, text, textX, textY);
        }
    }

    @Override
    public void dispose() {
        if (texture != null) texture.dispose();
        if (bitmapFont != null) bitmapFont.dispose();
    }
}
