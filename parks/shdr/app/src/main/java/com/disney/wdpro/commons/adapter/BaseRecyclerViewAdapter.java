package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.Lists;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class BaseRecyclerViewAdapter extends RecyclerView.Adapter {
    protected static final int NO_POSITION = -1;
    protected SparseArrayCompat accessibilityDelegateAdapters;
    protected SparseArrayCompat delegateAdapters;
    protected final List<RecyclerViewType> items = Lists.newArrayList();

    protected void addViewTypeOnceAndNotify(int i, RecyclerViewType recyclerViewType) {
        if (this.items.indexOf(recyclerViewType) == -1) {
            this.items.add(i, recyclerViewType);
            notifyItemInserted(i);
        }
    }

    protected void addViewTypeOnceAndNotify(RecyclerViewType recyclerViewType) {
        addViewTypeOnceAndNotify(this.items.size(), recyclerViewType);
    }

    protected void clearItemsAndNotify() {
        if (this.items.isEmpty()) {
            return;
        }
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.items.get(i) != null) {
            return this.items.get(i).getViewType();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AccessibilityDelegateAdapter accessibilityDelegateAdapter;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        ((DelegateAdapter) this.delegateAdapters.get(getItemViewType(i))).onBindViewHolder(viewHolder, this.items.get(i));
        SparseArrayCompat sparseArrayCompat = this.accessibilityDelegateAdapters;
        if (sparseArrayCompat == null || (accessibilityDelegateAdapter = (AccessibilityDelegateAdapter) sparseArrayCompat.get(getItemViewType(i))) == null) {
            return;
        }
        accessibilityDelegateAdapter.onBindViewHolderAccessibility(viewHolder, this.items.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return ((DelegateAdapter) this.delegateAdapters.get(i)).onCreateViewHolder(viewGroup);
    }

    protected int removeViewTypeAndNotify(RecyclerViewType recyclerViewType) {
        int iIndexOf = this.items.indexOf(recyclerViewType);
        if (iIndexOf != -1) {
            this.items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
        return iIndexOf;
    }
}
