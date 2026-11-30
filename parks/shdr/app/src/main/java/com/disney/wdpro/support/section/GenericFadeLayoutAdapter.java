package com.disney.wdpro.support.section;

import android.view.View;
import com.disney.wdpro.commons.adapter.GenericDelegateAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class GenericFadeLayoutAdapter extends GenericDelegateAdapter<FadeRecyclerViewType> {
    public GenericFadeLayoutAdapter(int i) {
        super(i);
    }

    public GenericFadeLayoutAdapter(int i, View.OnClickListener onClickListener) {
        super(i, onClickListener);
    }

    @Override // com.disney.wdpro.commons.adapter.GenericDelegateAdapter
    public void onBindViewHolder(GenericDelegateAdapter.GenericViewHolder genericViewHolder, FadeRecyclerViewType fadeRecyclerViewType) {
        super.onBindViewHolder(genericViewHolder, fadeRecyclerViewType);
        if (genericViewHolder instanceof FadeViewHolder) {
            ((FadeViewHolder) genericViewHolder).changeFade(fadeRecyclerViewType.shouldFade());
        }
    }
}
