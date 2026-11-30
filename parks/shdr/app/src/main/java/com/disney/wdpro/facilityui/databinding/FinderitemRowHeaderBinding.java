package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowHeaderBinding implements ViewBinding {
    public final SnowballHeader finderDetailResortHeader;
    private final SnowballHeader rootView;

    private FinderitemRowHeaderBinding(SnowballHeader snowballHeader, SnowballHeader snowballHeader2) {
        this.rootView = snowballHeader;
        this.finderDetailResortHeader = snowballHeader2;
    }

    public static FinderitemRowHeaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SnowballHeader snowballHeader = (SnowballHeader) view;
        return new FinderitemRowHeaderBinding(snowballHeader, snowballHeader);
    }

    public static FinderitemRowHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public SnowballHeader getRoot() {
        return this.rootView;
    }
}
