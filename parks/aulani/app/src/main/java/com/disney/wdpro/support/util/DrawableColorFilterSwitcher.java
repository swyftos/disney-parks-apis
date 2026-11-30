package com.disney.wdpro.support.util;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DrawableColorFilterSwitcher implements View.OnTouchListener {
    private int changeColor;
    private int defaultColor;
    private Drawable onTouchedDrawable;

    public DrawableColorFilterSwitcher(Drawable onTouchedDrawable, int defaultColor, int changeColor) {
        this.onTouchedDrawable = onTouchedDrawable;
        this.defaultColor = defaultColor;
        this.changeColor = changeColor;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            this.onTouchedDrawable.setColorFilter(new PorterDuffColorFilter(this.changeColor, PorterDuff.Mode.SRC_ATOP));
            return false;
        }
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        this.onTouchedDrawable.setColorFilter(new PorterDuffColorFilter(this.defaultColor, PorterDuff.Mode.SRC_ATOP));
        return false;
    }
}
