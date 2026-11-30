package com.disney.wdpro.ma.support.hyperion.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.hyperion.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class MaLayoutHyperionRadioGroupBinding implements a {
    private final View rootView;

    private MaLayoutHyperionRadioGroupBinding(View view) {
        this.rootView = view;
    }

    public static MaLayoutHyperionRadioGroupBinding bind(View view) {
        if (view != null) {
            return new MaLayoutHyperionRadioGroupBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static MaLayoutHyperionRadioGroupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ma_layout_hyperion_radio_group, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
