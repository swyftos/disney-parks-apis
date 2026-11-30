package com.disney.wdpro.support.util;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CtaOnTouchListener implements View.OnTouchListener {
    private final Context context;
    private final int releaseColor;
    private final int touchColor;

    public CtaOnTouchListener(Context context, int touchColor, int releaseColor) {
        this.context = context;
        this.touchColor = touchColor;
        this.releaseColor = releaseColor;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            ((TextView) v).setTextColor(ContextCompat.getColor(this.context, this.touchColor));
            return false;
        }
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        ((TextView) v).setTextColor(ContextCompat.getColor(this.context, this.releaseColor));
        return false;
    }
}
