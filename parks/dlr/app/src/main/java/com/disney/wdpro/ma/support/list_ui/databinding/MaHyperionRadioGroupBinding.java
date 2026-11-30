package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.list_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaHyperionRadioGroupBinding implements a {
    public final MAHyperionRadioGroup maHyperionRadioGroup;
    private final MAHyperionRadioGroup rootView;

    private MaHyperionRadioGroupBinding(MAHyperionRadioGroup mAHyperionRadioGroup, MAHyperionRadioGroup mAHyperionRadioGroup2) {
        this.rootView = mAHyperionRadioGroup;
        this.maHyperionRadioGroup = mAHyperionRadioGroup2;
    }

    public static MaHyperionRadioGroupBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MAHyperionRadioGroup mAHyperionRadioGroup = (MAHyperionRadioGroup) view;
        return new MaHyperionRadioGroupBinding(mAHyperionRadioGroup, mAHyperionRadioGroup);
    }

    public static MaHyperionRadioGroupBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaHyperionRadioGroupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_hyperion_radio_group, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAHyperionRadioGroup getRoot() {
        return this.rootView;
    }
}
