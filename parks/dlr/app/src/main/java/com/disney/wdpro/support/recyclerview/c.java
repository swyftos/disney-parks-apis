package com.disney.wdpro.support.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class c<H extends RecyclerView.g0, T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.c<H, T> {
    private final com.disney.wdpro.commons.adapter.c delegateAdapter;

    protected c(com.disney.wdpro.commons.adapter.c cVar) {
        this.delegateAdapter = cVar;
    }

    public void onBindViewHolder(H h, T t) {
        this.delegateAdapter.onBindViewHolder(h, t);
    }

    public H onCreateViewHolder(ViewGroup viewGroup) {
        return (H) this.delegateAdapter.onCreateViewHolder(viewGroup);
    }
}
