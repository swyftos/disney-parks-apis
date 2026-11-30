package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ApItemHeaderContainerBinding implements a {
    private final SnowballHeader rootView;
    public final SnowballHeader snowballHeader;

    private ApItemHeaderContainerBinding(SnowballHeader snowballHeader, SnowballHeader snowballHeader2) {
        this.rootView = snowballHeader;
        this.snowballHeader = snowballHeader2;
    }

    public static ApItemHeaderContainerBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SnowballHeader snowballHeader = (SnowballHeader) view;
        return new ApItemHeaderContainerBinding(snowballHeader, snowballHeader);
    }

    public static ApItemHeaderContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ApItemHeaderContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ap_item_header_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public SnowballHeader getRoot() {
        return this.rootView;
    }
}
