package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.ui.R;
import com.disney.wdpro.ma.ui.views.MADrawableSpecButton;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaDrawableSpecButtonAdapterViewBinding implements a {
    public final MADrawableSpecButton maDrawableSpecButton;
    private final MADrawableSpecButton rootView;

    private MaDrawableSpecButtonAdapterViewBinding(MADrawableSpecButton mADrawableSpecButton, MADrawableSpecButton mADrawableSpecButton2) {
        this.rootView = mADrawableSpecButton;
        this.maDrawableSpecButton = mADrawableSpecButton2;
    }

    public static MaDrawableSpecButtonAdapterViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MADrawableSpecButton mADrawableSpecButton = (MADrawableSpecButton) view;
        return new MaDrawableSpecButtonAdapterViewBinding(mADrawableSpecButton, mADrawableSpecButton);
    }

    public static MaDrawableSpecButtonAdapterViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaDrawableSpecButtonAdapterViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_drawable_spec_button_adapter_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MADrawableSpecButton getRoot() {
        return this.rootView;
    }
}
