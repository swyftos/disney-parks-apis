package com.disney.wdpro.support.views;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class n implements View.OnClickListener {
    public static final int DEFAULT_MINIMUM_INTERVAL = 1000;
    private m debounceClick;

    protected n(long j) {
        this.debounceClick = new m(j);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.debounceClick.a(view)) {
            onDebouncedClick(view);
        }
    }

    public abstract void onDebouncedClick(View view);

    protected n() {
        this(1000L);
    }
}
