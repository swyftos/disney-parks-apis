package com.disney.wdpro.facility.flex;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class j implements View.OnTouchListener {
    private int changeColor;
    private int defaultColor;
    private Drawable onTouchedDrawable;

    public j(Drawable drawable, int i, int i2) {
        this.onTouchedDrawable = drawable;
        this.defaultColor = i;
        this.changeColor = i2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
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
