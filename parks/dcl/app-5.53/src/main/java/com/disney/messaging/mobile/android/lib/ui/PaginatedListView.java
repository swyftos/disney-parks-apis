package com.disney.messaging.mobile.android.lib.ui;

import android.view.View;
import android.widget.ListAdapter;
import com.disney.messaging.mobile.android.lib.ui.adapter.InfiniteScrollAdapter;
import com.disney.messaging.mobile.android.lib.ui.listener.PageFetchedListener;
import com.disney.messaging.mobile.android.lib.ui.util.InflaterUtils;
import com.disney.messaging.mobile.android.lib.ui.util.UIUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class PaginatedListView<T> extends AsyncListView implements PageFetchedListener {
    private String errorDialogTitle;
    private View progressBarFooter;

    protected abstract InfiniteScrollAdapter<T> createAdapter();

    public void load() {
        removeFooterView(this.progressBarFooter);
        setAdapter((ListAdapter) null);
        loading();
        View viewInflateProgressBarFooter = InflaterUtils.inflateProgressBarFooter(getContext(), this);
        this.progressBarFooter = viewInflateProgressBarFooter;
        addFooterView(viewInflateProgressBarFooter);
        InfiniteScrollAdapter<T> infiniteScrollAdapterCreateAdapter = createAdapter();
        infiniteScrollAdapterCreateAdapter.setPageFetchedListener(this);
        setAdapter((ListAdapter) infiniteScrollAdapterCreateAdapter);
        infiniteScrollAdapterCreateAdapter.init();
    }

    @Override // com.disney.messaging.mobile.android.lib.ui.listener.PageFetchedListener
    public void onPageFetched(boolean z) {
        loaded();
        if (z) {
            return;
        }
        removeFooterView(this.progressBarFooter);
    }

    public void onFetchError(RuntimeException runtimeException) {
        loaded();
        removeFooterView(this.progressBarFooter);
        UIUtils.showDialog(this.errorDialogTitle, runtimeException.getMessage(), getContext());
    }
}
