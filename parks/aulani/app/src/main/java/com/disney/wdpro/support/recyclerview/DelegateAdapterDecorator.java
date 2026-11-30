package com.disney.wdpro.support.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class DelegateAdapterDecorator<H extends RecyclerView.ViewHolder, T extends RecyclerViewType> implements DelegateAdapter<H, T> {
    private final DelegateAdapter delegateAdapter;

    protected DelegateAdapterDecorator(DelegateAdapter delegateAdapter) {
        this.delegateAdapter = delegateAdapter;
    }

    public H onCreateViewHolder(ViewGroup viewGroup) {
        return (H) this.delegateAdapter.onCreateViewHolder(viewGroup);
    }

    public void onBindViewHolder(H holder, T item) {
        this.delegateAdapter.onBindViewHolder(holder, item);
    }
}
