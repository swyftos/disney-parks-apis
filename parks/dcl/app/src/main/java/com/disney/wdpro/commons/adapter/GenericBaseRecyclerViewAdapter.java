package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class GenericBaseRecyclerViewAdapter<T extends RecyclerViewType> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    protected static final int NO_POSITION = -1;
    protected SparseArrayCompat<DelegateAdapter> delegateAdapters;
    protected final List<T> items;

    public GenericBaseRecyclerViewAdapter() {
        this.items = Lists.newArrayList();
        this.delegateAdapters = new SparseArrayCompat<>();
    }

    public List<T> getItems() {
        return this.items;
    }

    public SparseArrayCompat<DelegateAdapter> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    public void setDelegateAdapters(SparseArrayCompat<DelegateAdapter> sparseArrayCompat) {
        this.delegateAdapters = sparseArrayCompat;
    }

    public GenericBaseRecyclerViewAdapter(Map<Integer, DelegateAdapter> map) {
        this.items = Lists.newArrayList();
        this.delegateAdapters = new SparseArrayCompat<>(map.size());
        for (Map.Entry<Integer, DelegateAdapter> entry : map.entrySet()) {
            this.delegateAdapters.put(entry.getKey().intValue(), entry.getValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        DelegateAdapter delegateAdapter = this.delegateAdapters.get(i);
        if (delegateAdapter == null) {
            throw new IllegalStateException("The method onCreateViewHolder cannot return null");
        }
        return delegateAdapter.onCreateViewHolder(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DelegateAdapter delegateAdapter = this.delegateAdapters.get(getItemViewType(i));
        if (delegateAdapter != null) {
            delegateAdapter.onBindViewHolder(viewHolder, this.items.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        DelegateAdapter delegateAdapter = this.delegateAdapters.get(getItemViewType(i));
        if (delegateAdapter != null) {
            if (CollectionsUtils.isNullOrEmpty(list)) {
                onBindViewHolder(viewHolder, i);
            } else {
                delegateAdapter.onBindViewHolder(viewHolder, this.items.get(i), list);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.items.get(i).getRecyclerViewType();
    }

    public void addViewTypeOnceAndNotify(T t) {
        addViewTypeOnceAndNotify(this.items.size(), t);
    }

    public void addViewTypeOnceAndNotify(int i, T t) {
        if (this.items.indexOf(t) == -1) {
            this.items.add(i, t);
            notifyItemInserted(i);
        }
    }

    public int removeViewTypeAndNotify(T t) {
        int iIndexOf = this.items.indexOf(t);
        if (iIndexOf != -1) {
            this.items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
        return iIndexOf;
    }

    public int getViewTypePosition(T t) {
        if (CollectionsUtils.isNullOrEmpty(this.items)) {
            return -1;
        }
        return this.items.indexOf(t);
    }

    public void notifySectionChanged(T t) {
        int viewTypePosition = getViewTypePosition(t);
        if (viewTypePosition != -1) {
            notifyItemChanged(viewTypePosition);
        }
    }

    public void clearItemsAndNotify() {
        if (this.items.isEmpty()) {
            return;
        }
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
    }

    public void removeItemsAfterAndNotify(int i) {
        int i2 = i + 1;
        if (i2 <= -1 || i2 >= this.items.size()) {
            return;
        }
        List<T> list = this.items;
        ArrayList arrayListNewArrayList = Lists.newArrayList(list.subList(i2, list.size()));
        this.items.removeAll(arrayListNewArrayList);
        notifyItemRangeRemoved(i2, arrayListNewArrayList.size());
    }

    public void removeItemsAfterAndNotify(T t) {
        removeItemsAfterAndNotify(this.items.indexOf(t));
    }

    public void setItemAndNotify(T t) {
        this.items.clear();
        this.items.add(t);
        notifyDataSetChanged();
    }

    public void setItemsAndNotify(List<T> list) {
        this.items.clear();
        this.items.addAll(list);
        notifyDataSetChanged();
    }
}
