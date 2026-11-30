package com.disney.wdpro.support.views;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class DebouncedOnItemClickListener implements AdapterView.OnItemClickListener {
    private DebounceClick debounceClick;

    public abstract void onDebouncedClick(AdapterView<?> adapterView, View v, int position, long itemId);

    protected DebouncedOnItemClickListener(long minimumInterval) {
        this.debounceClick = new DebounceClick(minimumInterval);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View clickedView, int position, long itemId) {
        if (this.debounceClick.debounceClick(clickedView)) {
            onDebouncedClick(adapterView, clickedView, position, itemId);
        }
    }
}
