package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.u0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e<T extends g> extends RecyclerView.h<RecyclerView.f0> {
    protected static final int NO_POSITION = -1;
    protected m1<c> delegateAdapters;
    protected final List<T> items;

    public e() {
        this.items = u0.h();
        this.delegateAdapters = new m1<>();
    }

    public void addViewTypeOnceAndNotify(T t) {
        addViewTypeOnceAndNotify(this.items.size(), t);
    }

    public void clearItemsAndNotify() {
        if (this.items.isEmpty()) {
            return;
        }
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
    }

    public m1<c> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int i) {
        return this.items.get(i).getViewType();
    }

    public List<T> getItems() {
        return this.items;
    }

    public int getViewTypePosition(T t) {
        return !bp.d.a(this.items) ? this.items.indexOf(t) : NO_POSITION;
    }

    public void notifySectionChanged(T t) {
        int viewTypePosition = getViewTypePosition(t);
        if (viewTypePosition != NO_POSITION) {
            notifyItemChanged(viewTypePosition);
        }
    }

    public void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        c cVar = (c) this.delegateAdapters.e(getItemViewType(i));
        if (cVar != null) {
            cVar.onBindViewHolder(f0Var, this.items.get(i));
        }
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        c cVar = (c) this.delegateAdapters.e(i);
        if (cVar != null) {
            return cVar.onCreateViewHolder(viewGroup);
        }
        throw new IllegalStateException("The method onCreateViewHolder cannot return null");
    }

    public void removeItemsAfterAndNotify(int i) {
        int i2 = i + 1;
        if (i2 <= NO_POSITION || i2 >= this.items.size()) {
            return;
        }
        List<T> list = this.items;
        ArrayList arrayListI = u0.i(list.subList(i2, list.size()));
        this.items.removeAll(arrayListI);
        notifyItemRangeRemoved(i2, arrayListI.size());
    }

    public int removeViewTypeAndNotify(T t) {
        int iIndexOf = this.items.indexOf(t);
        if (iIndexOf != NO_POSITION) {
            this.items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
        return iIndexOf;
    }

    public void setDelegateAdapters(m1<c> m1Var) {
        this.delegateAdapters = m1Var;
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

    public void addViewTypeOnceAndNotify(int i, T t) {
        if (this.items.indexOf(t) == NO_POSITION) {
            this.items.add(i, t);
            notifyItemInserted(i);
        }
    }

    public void onBindViewHolder(RecyclerView.f0 f0Var, int i, List<Object> list) {
        c cVar = (c) this.delegateAdapters.e(getItemViewType(i));
        if (cVar != null) {
            if (bp.d.a(list)) {
                onBindViewHolder(f0Var, i);
            } else {
                cVar.onBindViewHolder(f0Var, this.items.get(i), list);
            }
        }
    }

    public e(Map<Integer, c> map) {
        this.items = u0.h();
        this.delegateAdapters = new m1<>(map.size());
        for (Map.Entry<Integer, c> entry : map.entrySet()) {
            this.delegateAdapters.m(entry.getKey().intValue(), entry.getValue());
        }
    }

    public void removeItemsAfterAndNotify(T t) {
        removeItemsAfterAndNotify(this.items.indexOf(t));
    }
}
