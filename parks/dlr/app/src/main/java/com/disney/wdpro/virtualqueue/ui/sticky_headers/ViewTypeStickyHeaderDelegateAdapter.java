package com.disney.wdpro.virtualqueue.ui.sticky_headers;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface ViewTypeStickyHeaderDelegateAdapter<VH extends RecyclerView.g0, T extends g> extends c<VH, T> {
    void onBindStickyHeaderViewHolder(VH vh, T t);

    /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar);

    /* bridge */ /* synthetic */ default void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    /* synthetic */ RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup);
}
