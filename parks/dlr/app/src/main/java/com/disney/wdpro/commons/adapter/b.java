package com.disney.wdpro.commons.adapter;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Deprecated
public class b extends e<g> {
    protected m1<a> accessibilityDelegateAdapters;

    @Override // com.disney.wdpro.commons.adapter.e
    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar;
        super.onBindViewHolder(g0Var, i);
        m1<a> m1Var = this.accessibilityDelegateAdapters;
        if (m1Var == null || (aVar = (a) m1Var.e(getItemViewType(i))) == null) {
            return;
        }
        aVar.onBindViewHolderAccessibility(g0Var, (g) this.items.get(i));
    }
}
