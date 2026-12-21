package com.sticky.emokeyboard;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class KeyboardState {
    private String contentDescription;
    private int icon;
    private ImageView iconImage;
    private int id;
    private KeyboardCreator keyboardCreator;
    private Fragment keyboardFragment;

    public interface KeyboardCreator {
        Fragment onKeyboardCreate();
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    protected void setIconImage(ImageView imageView) {
        this.iconImage = imageView;
    }

    protected ImageView getIconImage() {
        return this.iconImage;
    }

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public Fragment getKeyboardFragment() {
        KeyboardCreator keyboardCreator;
        if (this.keyboardFragment == null && (keyboardCreator = this.keyboardCreator) != null) {
            this.keyboardFragment = keyboardCreator.onKeyboardCreate();
        }
        return this.keyboardFragment;
    }

    public void setKeyboardCreator(KeyboardCreator keyboardCreator) {
        this.keyboardCreator = keyboardCreator;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }
}
