package com.disney.wdpro.support.recyclerview.fade;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ActionsItemTouchListener implements RecyclerView.OnItemTouchListener {
    private final boolean disableAllActions;
    private final boolean disableClicks;

    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }

    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
    }

    public ActionsItemTouchListener(boolean disableClicks) {
        this.disableClicks = disableClicks;
        this.disableAllActions = false;
    }

    public ActionsItemTouchListener(boolean disableClicks, boolean disableAllActions) {
        this.disableClicks = disableClicks;
        this.disableAllActions = disableAllActions;
    }

    public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        if (e.getAction() == 0) {
            return this.disableClicks;
        }
        return this.disableAllActions;
    }
}
