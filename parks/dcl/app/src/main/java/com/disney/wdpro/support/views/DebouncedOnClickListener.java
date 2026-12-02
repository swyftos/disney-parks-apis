package com.disney.wdpro.support.views;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public abstract class DebouncedOnClickListener implements View.OnClickListener {
    private DebounceClick debounceClick;

    public abstract void onDebouncedClick(View v);

    protected DebouncedOnClickListener(long minimumInterval) {
        this.debounceClick = new DebounceClick(minimumInterval);
    }

    protected DebouncedOnClickListener() {
        this(1000L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View clickedView) {
        if (this.debounceClick.debounceClick(clickedView)) {
            onDebouncedClick(clickedView);
        }
    }
}
