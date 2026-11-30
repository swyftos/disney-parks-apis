package com.disney.wdpro.support.views;

import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class DebouncedOnClickListener implements View.OnClickListener {
    public static final int DEFAULT_MINIMUM_INTERVAL = 1000;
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
