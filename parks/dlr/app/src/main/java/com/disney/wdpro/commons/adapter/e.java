package com.disney.wdpro.commons.adapter;

import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class e<T extends g> extends RecyclerView.h<RecyclerView.g0> {
    protected static final int NO_POSITION = -1;
    protected m1<c> delegateAdapters;
    protected final List<T> items;

    public e() {
        this.items = n1.i();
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
        if (com.disney.wdpro.commons.utils.d.a(this.items)) {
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

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c cVar = (c) this.delegateAdapters.e(getItemViewType(i));
        if (cVar != null) {
            cVar.onBindViewHolder(g0Var, this.items.get(i));
        }
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        c cVar = (c) this.delegateAdapters.e(i);
        if (cVar != null) {
            return cVar.onCreateViewHolder(viewGroup);
        }
        throw new IllegalStateException("The method onCreateViewHolder cannot return null");
    }

    public void removeItemsAfterAndNotify(int i) {
        int i2 = i + 1;
        if (i2 <= -1 || i2 >= this.items.size()) {
            return;
        }
        List<T> list = this.items;
        ArrayList arrayListJ = n1.j(list.subList(i2, list.size()));
        this.items.removeAll(arrayListJ);
        notifyItemRangeRemoved(i2, arrayListJ.size());
    }

    public int removeViewTypeAndNotify(T t) {
        int iIndexOf = this.items.indexOf(t);
        if (iIndexOf != -1) {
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
        if (this.items.indexOf(t) == -1) {
            this.items.add(i, t);
            notifyItemInserted(i);
        }
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i, List<Object> list) {
        c cVar = (c) this.delegateAdapters.e(getItemViewType(i));
        if (cVar != null) {
            if (com.disney.wdpro.commons.utils.d.a(list)) {
                onBindViewHolder(g0Var, i);
            } else {
                cVar.onBindViewHolder(g0Var, this.items.get(i), list);
            }
        }
    }

    public e(Map<Integer, c> map) {
        this.items = n1.i();
        this.delegateAdapters = new m1<>(map.size());
        for (Map.Entry<Integer, c> entry : map.entrySet()) {
            this.delegateAdapters.k(entry.getKey().intValue(), entry.getValue());
        }
    }

    public void removeItemsAfterAndNotify(T t) {
        removeItemsAfterAndNotify(this.items.indexOf(t));
    }
}
