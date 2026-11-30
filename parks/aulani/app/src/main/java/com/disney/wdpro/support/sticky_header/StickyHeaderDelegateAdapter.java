package com.disney.wdpro.support.sticky_header;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface StickyHeaderDelegateAdapter<H extends RecyclerView.ViewHolder, T extends RecyclerViewType> extends DelegateAdapter<H, T> {
    void onBindStickyHeaderViewHolder(H holder, T item);
}
