package com.disney.wdpro.support.section;

import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.adapter.GenericDelegateAdapter;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class FadeViewHolder extends GenericDelegateAdapter.GenericViewHolder {
    private final View fadeView;

    public FadeViewHolder(ViewGroup viewGroup, int i) {
        this(viewGroup, i, null);
    }

    public FadeViewHolder(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        super(viewGroup, i, onClickListener);
        View viewFindViewById = this.itemView.findViewById(R.id.fade_view);
        this.fadeView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(onClickListener);
        }
    }

    public void changeFade(boolean z) {
        View view = this.fadeView;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }
}
