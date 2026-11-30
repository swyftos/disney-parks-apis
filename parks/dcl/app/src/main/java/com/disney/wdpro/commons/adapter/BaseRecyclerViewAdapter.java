package com.disney.wdpro.commons.adapter;

import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class BaseRecyclerViewAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    protected SparseArrayCompat<AccessibilityDelegateAdapter> accessibilityDelegateAdapters;

    @Override // com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AccessibilityDelegateAdapter accessibilityDelegateAdapter;
        super.onBindViewHolder(viewHolder, i);
        SparseArrayCompat<AccessibilityDelegateAdapter> sparseArrayCompat = this.accessibilityDelegateAdapters;
        if (sparseArrayCompat == null || (accessibilityDelegateAdapter = sparseArrayCompat.get(getItemViewType(i))) == null) {
            return;
        }
        accessibilityDelegateAdapter.onBindViewHolderAccessibility(viewHolder, (RecyclerViewType) this.items.get(i));
    }
}
