package com.go.disney.disneycruise.widget.adapter;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MultiViewTypeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private SparseArray<Delegate> delegateMap = new SparseArray<>();
    private List<Integer> viewTypeList = new ArrayList();
    private List<Object> itemList = new ArrayList();

    protected void putDelegate(int i, Delegate delegate) {
        this.delegateMap.put(i, delegate);
    }

    protected void clearItemList() {
        this.viewTypeList.clear();
        this.itemList.clear();
        notifyDataSetChanged();
    }

    protected void setItemList(int i, List<?> list) {
        this.viewTypeList.clear();
        this.itemList.clear();
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.viewTypeList.add(Integer.valueOf(i));
        }
        this.itemList.addAll(list);
        notifyDataSetChanged();
    }

    protected void addItem(int i, Object obj) {
        this.viewTypeList.add(Integer.valueOf(i));
        this.itemList.add(obj);
        notifyItemInserted(this.itemList.size() - 1);
    }

    protected void addItems(int i, List<?> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.viewTypeList.add(Integer.valueOf(i));
        }
        this.itemList.addAll(list);
        notifyItemRangeInserted(this.itemList.size() - list.size(), list.size());
    }

    protected void insertItem(int i, Object obj, int i2) {
        this.viewTypeList.add(i2, Integer.valueOf(i));
        this.itemList.add(i2, obj);
        notifyItemInserted(i2);
    }

    protected void insertItems(int i, List<?> list, int i2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.viewTypeList.add(i2 + i3, Integer.valueOf(i));
        }
        this.itemList.addAll(i2, list);
        notifyItemRangeInserted(i2, list.size());
    }

    protected void replaceItem(int i, Object obj, int i2) {
        this.viewTypeList.set(i2, Integer.valueOf(i));
        this.itemList.set(i2, obj);
        notifyItemChanged(i2);
    }

    protected void replaceItems(int i, List<?> list, int i2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            int i4 = i2 + i3;
            this.viewTypeList.set(i4, Integer.valueOf(i));
            this.itemList.set(i4, list.get(i3));
        }
        notifyItemRangeChanged(i2, list.size());
    }

    protected void removeItem(int i) {
        this.viewTypeList.remove(i);
        this.itemList.remove(i);
        notifyItemRemoved(i);
    }

    protected void removeItems(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            this.viewTypeList.remove(i4);
            this.itemList.remove(i4);
        }
        notifyItemRangeRemoved(i, i2);
    }

    public int getViewType(int i) {
        return this.viewTypeList.get(i).intValue();
    }

    public Object getItem(int i) {
        return this.itemList.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.delegateMap.get(i).onCreateViewHolder(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        this.delegateMap.get(viewHolder.getItemViewType()).onBindViewHolder(viewHolder, this.itemList.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.viewTypeList.get(i).intValue();
    }
}
