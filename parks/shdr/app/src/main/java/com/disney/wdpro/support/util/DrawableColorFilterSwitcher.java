package com.disney.wdpro.support.util;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DrawableColorFilterSwitcher implements View.OnTouchListener {
    private int changeColor;
    private int defaultColor;
    private Drawable onTouchedDrawable;

    public DrawableColorFilterSwitcher(Drawable drawable, int i, int i2) {
        this.onTouchedDrawable = drawable;
        this.defaultColor = i;
        this.changeColor = i2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.onTouchedDrawable.setColorFilter(this.changeColor, PorterDuff.Mode.SRC_ATOP);
            return false;
        }
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        this.onTouchedDrawable.setColorFilter(this.defaultColor, PorterDuff.Mode.SRC_ATOP);
        return false;
    }
}
