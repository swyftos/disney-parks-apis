package com.disney.wdpro.support.recyclerview;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class a extends c {
    private final com.disney.wdpro.commons.adapter.a accessibilityDelegateAdapter;

    public a(com.disney.wdpro.commons.adapter.c cVar, com.disney.wdpro.commons.adapter.a aVar) {
        super(cVar);
        this.accessibilityDelegateAdapter = aVar;
    }

    @Override // com.disney.wdpro.support.recyclerview.c
    public void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar) {
        super.onBindViewHolder(g0Var, gVar);
        this.accessibilityDelegateAdapter.onBindViewHolderAccessibility(g0Var, gVar);
    }
}
