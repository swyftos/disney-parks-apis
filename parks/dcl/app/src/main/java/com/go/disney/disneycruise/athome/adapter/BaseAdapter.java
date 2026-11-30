package com.go.disney.disneycruise.athome.adapter;

import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.LoaderViewDelegate;
import com.go.disney.disneycruise.athome.views.EmptyViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BaseAdapter extends BaseRecyclerViewAdapter {
    private LoaderViewDelegate.Model loaderItem;
    protected OnItemRemovedListener onItemRemovedListener;

    public interface OnItemRemovedListener {
        void onItemRemoved();
    }

    public BaseAdapter() {
        SparseArrayCompat<DelegateAdapter> sparseArrayCompat = new SparseArrayCompat<>();
        this.delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(22, new LoaderViewDelegate());
    }

    public void showLoader(String description) {
        showLoader(description, description);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showLoader(String str, String str2) {
        LoaderViewDelegate.Model model = new LoaderViewDelegate.Model(str);
        this.loaderItem = model;
        model.setContentDescription(str2);
        this.items.clear();
        this.items.add(this.loaderItem);
        notifyDataSetChanged();
    }

    public void hideLoader() {
        LoaderViewDelegate.Model model = this.loaderItem;
        if (model != null) {
            this.items.remove(model);
            this.loaderItem = null;
            notifyItemRemoved(0);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setItems(List<? extends RecyclerViewType> list) {
        this.items.clear();
        this.items.addAll(list);
        notifyItemRangeChanged(0, list.size());
    }

    public void clearItems() {
        clearItemsAndNotify();
    }

    public void removeItem(int position) {
        this.items.remove(position);
        notifyItemRemoved(position);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void replaceItem(int i, RecyclerViewType recyclerViewType) {
        this.items.set(i, (T) recyclerViewType);
        notifyItemChanged(i);
    }

    public void setOnItemRemovedListener(OnItemRemovedListener listener) {
        this.onItemRemovedListener = listener;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    void setEmptyState(String str, String str2) {
        this.items.clear();
        this.items.add(new EmptyViewHolder(str, str2));
        notifyDataSetChanged();
    }
}
