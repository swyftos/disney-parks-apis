package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface DelegateAdapter<H extends RecyclerView.ViewHolder, T extends RecyclerViewType> {
    void onBindViewHolder(H h, T t);

    H onCreateViewHolder(ViewGroup viewGroup);

    default void onBindViewHolder(H h, T t, List<Object> list) {
        onBindViewHolder(h, t);
    }
}
