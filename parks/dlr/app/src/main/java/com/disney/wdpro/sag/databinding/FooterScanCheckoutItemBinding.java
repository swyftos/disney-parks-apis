package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.custom.FooterScanCheckoutView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FooterScanCheckoutItemBinding implements a {
    public final FooterScanCheckoutView footerScanCheckoutItemView;
    private final FooterScanCheckoutView rootView;

    private FooterScanCheckoutItemBinding(FooterScanCheckoutView footerScanCheckoutView, FooterScanCheckoutView footerScanCheckoutView2) {
        this.rootView = footerScanCheckoutView;
        this.footerScanCheckoutItemView = footerScanCheckoutView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FooterScanCheckoutItemBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        FooterScanCheckoutView footerScanCheckoutView = (FooterScanCheckoutView) view;
        return new FooterScanCheckoutItemBinding(footerScanCheckoutView, footerScanCheckoutView);
    }

    public static FooterScanCheckoutItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FooterScanCheckoutItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.footer_scan_checkout_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FooterScanCheckoutView getRoot() {
        return this.rootView;
    }
}
