package com.disney.wdpro.virtualqueue.ui.sticky_headers;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface ViewTypeStickyHeaderDelegateAdapter<VH extends RecyclerView.f0, T extends g> extends c<VH, T> {
    void onBindStickyHeaderViewHolder(VH vh, T t);

    /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, g gVar);

    /* bridge */ /* synthetic */ default void onBindViewHolder(RecyclerView.f0 f0Var, g gVar, List list) {
        super.onBindViewHolder(f0Var, gVar, list);
    }

    /* synthetic */ RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup);
}
