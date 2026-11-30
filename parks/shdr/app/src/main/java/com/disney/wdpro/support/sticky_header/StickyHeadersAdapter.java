package com.disney.wdpro.support.sticky_header;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface StickyHeadersAdapter<VH extends RecyclerView.ViewHolder> {
    public static final int NO_STICKY_HEADER = -1;

    int getHeaderType(int i);

    int getItemCount();

    int getNextHeaderOffset();

    boolean isHeader(int i);

    void onBindHeaderViewHolder(VH vh, int i);

    void onBindStickyHeaderViewHolder(VH vh, int i);

    VH onCreateHeaderViewHolder(ViewGroup viewGroup, int i);

    VH onCreateViewHolder(ViewGroup viewGroup, int i);
}
