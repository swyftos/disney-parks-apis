package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface c<H extends RecyclerView.f0, T extends g> {
    void onBindViewHolder(H h, T t);

    default void onBindViewHolder(H h, T t, List<Object> list) {
        onBindViewHolder(h, t);
    }

    H onCreateViewHolder(ViewGroup viewGroup);
}
