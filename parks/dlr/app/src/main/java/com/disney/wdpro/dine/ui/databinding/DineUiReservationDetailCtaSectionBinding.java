package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.CTASection;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationDetailCtaSectionBinding implements a {
    public final CTASection reservationDetailCTASection;
    private final CTASection rootView;

    private DineUiReservationDetailCtaSectionBinding(CTASection cTASection, CTASection cTASection2) {
        this.rootView = cTASection;
        this.reservationDetailCTASection = cTASection2;
    }

    public static DineUiReservationDetailCtaSectionBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CTASection cTASection = (CTASection) view;
        return new DineUiReservationDetailCtaSectionBinding(cTASection, cTASection);
    }

    public static DineUiReservationDetailCtaSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationDetailCtaSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_detail_cta_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CTASection getRoot() {
        return this.rootView;
    }
}
