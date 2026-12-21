package com.disney.messaging.mobile.android.lib.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
