package com.disney.wdpro.commons.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class f<T extends g> implements c<a, T> {
    private int layoutId;
    private View.OnClickListener onClickListener;

    public static class a extends RecyclerView.f0 {
        public a(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            if (onClickListener != null) {
                ((RecyclerView.f0) this).itemView.setOnClickListener(onClickListener);
            }
        }
    }

    public f(int i) {
        this(i, null);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(a aVar, T t) {
    }

    public f(int i, View.OnClickListener onClickListener) {
        this.layoutId = i;
        this.onClickListener = onClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup, this.layoutId, this.onClickListener);
    }
}
