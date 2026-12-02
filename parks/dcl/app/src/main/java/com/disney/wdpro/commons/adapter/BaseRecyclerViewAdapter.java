package com.disney.wdpro.commons.adapter;

import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Deprecated
public class BaseRecyclerViewAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    protected SparseArrayCompat<AccessibilityDelegateAdapter> accessibilityDelegateAdapters;

    @Override // com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AccessibilityDelegateAdapter accessibilityDelegateAdapter;
        super.onBindViewHolder(viewHolder, i);
        SparseArrayCompat<AccessibilityDelegateAdapter> sparseArrayCompat = this.accessibilityDelegateAdapters;
        if (sparseArrayCompat == null || (accessibilityDelegateAdapter = (AccessibilityDelegateAdapter) sparseArrayCompat.get(getItemViewType(i))) == null) {
            return;
        }
        accessibilityDelegateAdapter.onBindViewHolderAccessibility(viewHolder, (RecyclerViewType) this.items.get(i));
    }
}
