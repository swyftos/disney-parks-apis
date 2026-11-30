package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamPaymentInfoDetailsView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentInfoSectionBinding implements a {
    public final OrionPamPaymentInfoDetailsView paymentInfoDetailsView;
    private final OrionPamPaymentInfoDetailsView rootView;

    private OrionPamPaymentInfoSectionBinding(OrionPamPaymentInfoDetailsView orionPamPaymentInfoDetailsView, OrionPamPaymentInfoDetailsView orionPamPaymentInfoDetailsView2) {
        this.rootView = orionPamPaymentInfoDetailsView;
        this.paymentInfoDetailsView = orionPamPaymentInfoDetailsView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionPamPaymentInfoSectionBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionPamPaymentInfoDetailsView orionPamPaymentInfoDetailsView = (OrionPamPaymentInfoDetailsView) view;
        return new OrionPamPaymentInfoSectionBinding(orionPamPaymentInfoDetailsView, orionPamPaymentInfoDetailsView);
    }

    public static OrionPamPaymentInfoSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionPamPaymentInfoSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_pam_payment_info_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionPamPaymentInfoDetailsView getRoot() {
        return this.rootView;
    }
}
