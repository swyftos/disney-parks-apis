package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.confirmation.views.OrionPaymentInfoDetailsView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentInfoSectionBinding implements a {
    public final OrionPaymentInfoDetailsView paymentInfoDetailsView;
    private final OrionPaymentInfoDetailsView rootView;

    private OrionPaymentInfoSectionBinding(OrionPaymentInfoDetailsView orionPaymentInfoDetailsView, OrionPaymentInfoDetailsView orionPaymentInfoDetailsView2) {
        this.rootView = orionPaymentInfoDetailsView;
        this.paymentInfoDetailsView = orionPaymentInfoDetailsView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionPaymentInfoSectionBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionPaymentInfoDetailsView orionPaymentInfoDetailsView = (OrionPaymentInfoDetailsView) view;
        return new OrionPaymentInfoSectionBinding(orionPaymentInfoDetailsView, orionPaymentInfoDetailsView);
    }

    public static OrionPaymentInfoSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionPaymentInfoSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_payment_info_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionPaymentInfoDetailsView getRoot() {
        return this.rootView;
    }
}
