package com.disney.wdpro.support.util;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class CtaOnTouchListener implements View.OnTouchListener {
    private final Context context;
    private final int releaseColor;
    private final int touchColor;

    public CtaOnTouchListener(Context context, int i, int i2) {
        this.context = context;
        this.touchColor = i;
        this.releaseColor = i2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            ((TextView) view).setTextColor(ContextCompat.getColor(this.context, this.touchColor));
            return false;
        }
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        ((TextView) view).setTextColor(ContextCompat.getColor(this.context, this.releaseColor));
        return false;
    }
}
