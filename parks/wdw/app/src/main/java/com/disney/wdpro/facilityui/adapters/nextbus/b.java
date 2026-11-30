package com.disney.wdpro.facilityui.adapters.nextbus;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class b implements com.disney.wdpro.commons.adapter.c {
    private final int layoutRes;

    public static class a extends RecyclerView.g0 {
        public a(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        }
    }

    public b(int i) {
        this.layoutRes = i;
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar) {
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup, this.layoutRes);
    }
}
