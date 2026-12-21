package com.disney.wdpro.commons.adapter;

import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
