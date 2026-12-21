package com.disney.messaging.mobile.android.lib.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.Paginable;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.ui.listener.PageFetchedListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class InfiniteScrollAdapter<T> extends ArrayAdapter<T> {
    private boolean hasMore;
    private boolean isLoading;
    private List<T> items;
    private PageFetchedListener pageFetchedListener;

    protected abstract void fetchPage(int i, Callback<Paginable<T>> callback);

    protected abstract View getCustomView(int i, View view, ViewGroup viewGroup);

    public InfiniteScrollAdapter(Context context, int i, List<T> list) {
        super(context, i, list);
        this.items = list;
    }

    public InfiniteScrollAdapter(Context context, int i) {
        this(context, i, new ArrayList());
    }

    public void setPageFetchedListener(PageFetchedListener pageFetchedListener) {
        this.pageFetchedListener = pageFetchedListener;
    }

    public void init() {
        clear();
        loadNextPage();
    }

    private void loadNextPage() {
        this.isLoading = true;
        fetchPage(getCount(), getCallback());
    }

    private Callback<Paginable<T>> getCallback() {
        return new Callback<Paginable<T>>() { // from class: com.disney.messaging.mobile.android.lib.ui.adapter.InfiniteScrollAdapter.1
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Paginable<T> paginable) {
                InfiniteScrollAdapter.this.addPage(paginable);
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                InfiniteScrollAdapter.this.notifyFetchError(umError);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPage(Paginable<T> paginable) {
        addAll(paginable.getMessagesHeaders());
        notifyDataSetChanged();
        boolean zHasMore = paginable.hasMore();
        this.hasMore = zHasMore;
        notifyPageFetched(zHasMore);
    }

    private void notifyPageFetched(boolean z) {
        this.isLoading = false;
        PageFetchedListener pageFetchedListener = this.pageFetchedListener;
        if (pageFetchedListener != null) {
            pageFetchedListener.onPageFetched(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFetchError(RuntimeException runtimeException) {
        this.isLoading = false;
        PageFetchedListener pageFetchedListener = this.pageFetchedListener;
        if (pageFetchedListener != null) {
            pageFetchedListener.onFetchError(runtimeException);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View customView = getCustomView(i, view, viewGroup);
        boolean z = i == getCount() - 1;
        boolean z2 = this.isLoading;
        if (z && !z2 && this.hasMore) {
            loadNextPage();
        }
        return customView;
    }

    public List<T> getItems() {
        return this.items;
    }
}
