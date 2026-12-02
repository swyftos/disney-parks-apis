package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface DelegateAdapter<H extends RecyclerView.ViewHolder, T extends RecyclerViewType> {
    void onBindViewHolder(H h, T t);

    H onCreateViewHolder(ViewGroup viewGroup);

    default void onBindViewHolder(H h, T t, List<Object> list) {
        onBindViewHolder(h, t);
    }
}
