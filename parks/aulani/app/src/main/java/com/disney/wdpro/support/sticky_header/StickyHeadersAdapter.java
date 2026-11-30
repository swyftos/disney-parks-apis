package com.disney.wdpro.support.sticky_header;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface StickyHeadersAdapter<H extends RecyclerView.ViewHolder> {
    public static final int NO_STICKY_HEADER = -1;

    int getHeaderType(int position);

    int getItemCount();

    int getNextHeaderOffset();

    boolean isHeader(int position);

    void onBindHeaderViewHolder(H viewHolder, int type);

    void onBindStickyHeaderViewHolder(H viewHolder, int type);

    H onCreateViewHolder(ViewGroup parent, int type);
}
