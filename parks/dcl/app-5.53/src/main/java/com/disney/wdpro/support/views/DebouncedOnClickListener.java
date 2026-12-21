package com.disney.wdpro.support.views;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
