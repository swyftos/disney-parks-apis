package com.disney.cruise.disneycruise.adapters;

import androidx.collection.SparseArrayCompat;
import com.disney.cruise.disneycruise.adapters.delegates.LoaderItemViewDelegate;
import com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BaseDelegateAdapter extends BaseRecyclerViewAdapter {
    private LoaderItemViewDelegate.Model loaderItem;
    protected OnItemRemovedListener onItemRemovedListener;

    public interface OnItemRemovedListener {
        void onItemRemoved();
    }

    public BaseDelegateAdapter() {
        SparseArrayCompat<DelegateAdapter> sparseArrayCompat = new SparseArrayCompat<>();
        this.delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(ViewType.LOADER_ITEM.ordinal(), new LoaderItemViewDelegate());
    }

    public void showLoader(String description) {
        showLoader(description, description);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showLoader(String str, String str2) {
        LoaderItemViewDelegate.Model model = new LoaderItemViewDelegate.Model(str);
        this.loaderItem = model;
        model.setContentDescription(str2);
        this.items.clear();
        this.items.add(this.loaderItem);
        notifyDataSetChanged();
    }

    public void hideLoader() {
        LoaderItemViewDelegate.Model model = this.loaderItem;
        if (model != null) {
            if (this.items.remove(model)) {
                notifyItemRemoved(0);
            }
            this.loaderItem = null;
        }
    }

    public void clearItems() {
        clearItemsAndNotify();
    }

    public void removeItem(int position) {
        if (position < 0 || this.items.size() < position + 1 || this.items.get(position) == null) {
            return;
        }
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
}
