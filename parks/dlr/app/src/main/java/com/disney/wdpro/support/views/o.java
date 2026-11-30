package com.disney.wdpro.support.views;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class o implements AdapterView.OnItemClickListener {
    private m debounceClick;

    protected o(long j) {
        this.debounceClick = new m(j);
    }

    public abstract void onDebouncedClick(AdapterView<?> adapterView, View view, int i, long j);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.debounceClick.a(view)) {
            onDebouncedClick(adapterView, view, i, j);
        }
    }
}
