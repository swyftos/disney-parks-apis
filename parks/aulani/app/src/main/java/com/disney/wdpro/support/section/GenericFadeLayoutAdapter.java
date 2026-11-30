package com.disney.wdpro.support.section;

import android.view.View;
import com.disney.wdpro.commons.adapter.GenericDelegateAdapter;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class GenericFadeLayoutAdapter extends GenericDelegateAdapter<FadeRecyclerViewType> {
    public GenericFadeLayoutAdapter(int layoutId) {
        super(layoutId);
    }

    public GenericFadeLayoutAdapter(int layoutId, View.OnClickListener listener) {
        super(layoutId, listener);
    }

    public void onBindViewHolder(GenericDelegateAdapter.GenericViewHolder holder, FadeRecyclerViewType item) {
        super.onBindViewHolder(holder, item);
        if (holder instanceof FadeViewHolder) {
            ((FadeViewHolder) holder).changeFade(item.shouldFade());
        }
    }
}
