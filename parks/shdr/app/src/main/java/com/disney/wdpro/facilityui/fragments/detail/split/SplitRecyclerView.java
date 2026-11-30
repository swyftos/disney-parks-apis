package com.disney.wdpro.facilityui.fragments.detail.split;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SplitRecyclerView extends RecyclerView {
    private boolean dispatch;

    public SplitRecyclerView(Context context) {
        super(context);
        this.dispatch = true;
    }

    public SplitRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dispatch = true;
    }

    public SplitRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dispatch = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.dispatch && super.dispatchTouchEvent(motionEvent);
    }

    public void enableTouchEvents(boolean z) {
        this.dispatch = z;
    }
}
