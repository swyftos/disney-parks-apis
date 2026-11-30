package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamOrderSummarySectionBinding implements a {
    public final OrionPamOrderSummaryDetailsView orderSummaryDetailsView;
    private final OrionPamOrderSummaryDetailsView rootView;

    private OrionPamOrderSummarySectionBinding(OrionPamOrderSummaryDetailsView orionPamOrderSummaryDetailsView, OrionPamOrderSummaryDetailsView orionPamOrderSummaryDetailsView2) {
        this.rootView = orionPamOrderSummaryDetailsView;
        this.orderSummaryDetailsView = orionPamOrderSummaryDetailsView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionPamOrderSummarySectionBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionPamOrderSummaryDetailsView orionPamOrderSummaryDetailsView = (OrionPamOrderSummaryDetailsView) view;
        return new OrionPamOrderSummarySectionBinding(orionPamOrderSummaryDetailsView, orionPamOrderSummaryDetailsView);
    }

    public static OrionPamOrderSummarySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionPamOrderSummarySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_pam_order_summary_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionPamOrderSummaryDetailsView getRoot() {
        return this.rootView;
    }
}
