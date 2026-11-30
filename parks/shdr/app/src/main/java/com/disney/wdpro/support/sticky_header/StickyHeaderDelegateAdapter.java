package com.disney.wdpro.support.sticky_header;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface StickyHeaderDelegateAdapter<VH extends RecyclerView.ViewHolder, T extends RecyclerViewType> extends DelegateAdapter<VH, T> {
    void onBindStickyHeaderViewHolder(VH vh, T t);
}
