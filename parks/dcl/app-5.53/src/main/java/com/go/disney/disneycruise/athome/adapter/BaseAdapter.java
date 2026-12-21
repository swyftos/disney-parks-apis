package com.go.disney.disneycruise.athome.adapter;

import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.LoaderViewDelegate;
import com.go.disney.disneycruise.athome.views.EmptyViewHolder;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BaseAdapter extends BaseRecyclerViewAdapter {
    private LoaderViewDelegate.Model loaderItem;
    protected OnItemRemovedListener onItemRemovedListener;

    public interface OnItemRemovedListener {
        void onItemRemoved();
    }

    public BaseAdapter() {
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(22, new LoaderViewDelegate());
    }

    public void showLoader(String description) {
        showLoader(description, description);
    }

    public void showLoader(String description, String contentDescription) {
        LoaderViewDelegate.Model model = new LoaderViewDelegate.Model(description);
        this.loaderItem = model;
        model.setContentDescription(contentDescription);
        ((GenericBaseRecyclerViewAdapter) this).items.clear();
        ((GenericBaseRecyclerViewAdapter) this).items.add(this.loaderItem);
        notifyDataSetChanged();
    }

    public void hideLoader() {
        LoaderViewDelegate.Model model = this.loaderItem;
        if (model != null) {
            ((GenericBaseRecyclerViewAdapter) this).items.remove(model);
            this.loaderItem = null;
            notifyItemRemoved(0);
        }
    }

    public void setItems(List<? extends RecyclerViewType> items) {
        ((GenericBaseRecyclerViewAdapter) this).items.clear();
        ((GenericBaseRecyclerViewAdapter) this).items.addAll(items);
        notifyItemRangeChanged(0, items.size());
    }

    public void clearItems() {
        clearItemsAndNotify();
    }

    public void removeItem(int position) {
        ((GenericBaseRecyclerViewAdapter) this).items.remove(position);
        notifyItemRemoved(position);
    }

    public void replaceItem(int position, RecyclerViewType recyclerViewType) {
        ((GenericBaseRecyclerViewAdapter) this).items.set(position, recyclerViewType);
        notifyItemChanged(position);
    }

    public void setOnItemRemovedListener(OnItemRemovedListener listener) {
        this.onItemRemovedListener = listener;
    }

    void setEmptyState(final String icon, final String title) {
        ((GenericBaseRecyclerViewAdapter) this).items.clear();
        ((GenericBaseRecyclerViewAdapter) this).items.add(new EmptyViewHolder(icon, title));
        notifyDataSetChanged();
    }
}
