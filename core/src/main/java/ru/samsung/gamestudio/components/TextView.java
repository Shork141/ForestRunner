package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextView extends View {

    protected String text;
    protected BitmapFont font;

    public TextView(BitmapFont font, float x, float y, String text) {
        super(x, y);
        this.font = font;
        updateTextContent(text);
    }

    public TextView(BitmapFont font, float x, float y) {
        super(x, y);
        this.font = font;
    }

    public void setText(String text) {
        updateTextContent(text);
    }

    private void updateTextContent(String newText) {
        this.text = newText;
        if (this.font != null && this.text != null) {
            GlyphLayout layout = new GlyphLayout(this.font, this.text);
            this.width = layout.width;
            this.height = layout.height;
        }
    }

    @Override
    public void draw(SpriteBatch batch) {
        if (text != null) {
            font.draw(batch, text, x, y + height);
        }
    }

    @Override
    public void dispose() {
        if (this.font != null) {
            this.font.dispose();
        }
    }
}
