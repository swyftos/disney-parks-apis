package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface c<H extends RecyclerView.g0, T extends g> {
    void onBindViewHolder(H h, T t);

    default void onBindViewHolder(H h, T t, List<Object> list) {
        onBindViewHolder(h, t);
    }

    H onCreateViewHolder(ViewGroup viewGroup);
}
