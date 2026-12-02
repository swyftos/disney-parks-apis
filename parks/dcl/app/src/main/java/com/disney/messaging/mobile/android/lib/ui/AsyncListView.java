package com.disney.messaging.mobile.android.lib.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AsyncListView extends ListView {
    private View busyIndicator;
    private TextView emptyIndicator;
    private View emptyView;
    private boolean isLoading;

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((ViewGroup) getParent()).addView(this.emptyView);
        setEmptyView(this.emptyView);
    }

    protected void setEmptyText(String str) {
        this.emptyIndicator.setText(str);
    }

    protected void loading() {
        this.isLoading = true;
        this.busyIndicator.setVisibility(0);
        this.emptyIndicator.setVisibility(8);
    }

    protected void loaded() {
        this.isLoading = false;
        this.busyIndicator.setVisibility(8);
        this.emptyIndicator.setVisibility(0);
    }
}
