package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.sag.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class OrderConfirmationDvicBannerLayoutBinding implements a {
    public final LinearLayoutCompat confirmationDvicBannerContainer;
    private final LinearLayoutCompat rootView;

    private OrderConfirmationDvicBannerLayoutBinding(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2) {
        this.rootView = linearLayoutCompat;
        this.confirmationDvicBannerContainer = linearLayoutCompat2;
    }

    public static OrderConfirmationDvicBannerLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
        return new OrderConfirmationDvicBannerLayoutBinding(linearLayoutCompat, linearLayoutCompat);
    }

    public static OrderConfirmationDvicBannerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrderConfirmationDvicBannerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.order_confirmation_dvic_banner_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
