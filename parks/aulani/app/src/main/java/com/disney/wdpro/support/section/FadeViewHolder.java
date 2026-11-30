package com.disney.wdpro.support.section;

import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.adapter.GenericDelegateAdapter;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FadeViewHolder extends GenericDelegateAdapter.GenericViewHolder {
    private final View fadeView;

    public FadeViewHolder(ViewGroup parent, int layoutId) {
        this(parent, layoutId, null);
    }

    public FadeViewHolder(ViewGroup parent, int layoutId, View.OnClickListener listener) {
        super(parent, layoutId, listener);
        View viewFindViewById = this.itemView.findViewById(R.id.fade_view);
        this.fadeView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(listener);
        }
    }

    public void changeFade(boolean shouldFade) {
        View view = this.fadeView;
        if (view != null) {
            view.setVisibility(shouldFade ? 0 : 8);
        }
    }
}
