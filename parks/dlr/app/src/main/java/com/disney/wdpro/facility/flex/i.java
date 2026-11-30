package com.disney.wdpro.facility.flex;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated
public class i implements View.OnTouchListener {
    private final Context context;
    private final int releaseColor;
    private final int touchColor;

    public i(Context context, int i, int i2) {
        this.context = context;
        this.touchColor = i;
        this.releaseColor = i2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            ((TextView) view).setTextColor(a.getColor(this.context, this.touchColor));
            return false;
        }
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        ((TextView) view).setTextColor(a.getColor(this.context, this.releaseColor));
        return false;
    }
}
