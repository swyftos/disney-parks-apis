package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.confirmation.views.OrionOrderSummaryDetailsView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOrderSummarySectionBinding implements a {
    public final OrionOrderSummaryDetailsView orderSummaryDetailsView;
    private final OrionOrderSummaryDetailsView rootView;

    private OrionOrderSummarySectionBinding(OrionOrderSummaryDetailsView orionOrderSummaryDetailsView, OrionOrderSummaryDetailsView orionOrderSummaryDetailsView2) {
        this.rootView = orionOrderSummaryDetailsView;
        this.orderSummaryDetailsView = orionOrderSummaryDetailsView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionOrderSummarySectionBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionOrderSummaryDetailsView orionOrderSummaryDetailsView = (OrionOrderSummaryDetailsView) view;
        return new OrionOrderSummarySectionBinding(orionOrderSummaryDetailsView, orionOrderSummaryDetailsView);
    }

    public static OrionOrderSummarySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionOrderSummarySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_order_summary_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionOrderSummaryDetailsView getRoot() {
        return this.rootView;
    }
}
