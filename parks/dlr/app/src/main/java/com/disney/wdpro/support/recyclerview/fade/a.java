package com.disney.wdpro.support.recyclerview.fade;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class a implements RecyclerView.u {
    private final boolean disableAllActions;
    private final boolean disableClicks;

    public a(boolean z, boolean z2) {
        this.disableClicks = z;
        this.disableAllActions = z2;
    }

    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        return motionEvent.getAction() == 0 ? this.disableClicks : this.disableAllActions;
    }

    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
