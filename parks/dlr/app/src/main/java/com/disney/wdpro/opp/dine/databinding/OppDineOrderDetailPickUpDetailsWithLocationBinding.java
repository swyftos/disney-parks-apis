package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailPickUpInfoSingleView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailPickUpDetailsWithLocationBinding implements a {
    public final Guideline guideline;
    public final OrderDetailPickUpInfoSingleView oppDinePickUpDetailLocation;
    public final OrderDetailPickUpInfoSingleView oppDinePickUpDetailOrderNumber;
    public final View orderSummaryDetailsDivider;
    private final ConstraintLayout rootView;

    private OppDineOrderDetailPickUpDetailsWithLocationBinding(ConstraintLayout constraintLayout, Guideline guideline, OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView, OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView2, View view) {
        this.rootView = constraintLayout;
        this.guideline = guideline;
        this.oppDinePickUpDetailLocation = orderDetailPickUpInfoSingleView;
        this.oppDinePickUpDetailOrderNumber = orderDetailPickUpInfoSingleView2;
        this.orderSummaryDetailsDivider = view;
    }

    public static OppDineOrderDetailPickUpDetailsWithLocationBinding bind(View view) {
        OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleViewA;
        OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleViewA2;
        View viewA;
        int i = R.id.guideline;
        Guideline guidelineA = b.a(view, i);
        if (guidelineA == null || (orderDetailPickUpInfoSingleViewA = b.a(view, (i = R.id.opp_dine_pick_up_detail_location))) == null || (orderDetailPickUpInfoSingleViewA2 = b.a(view, (i = R.id.opp_dine_pick_up_detail_order_number))) == null || (viewA = b.a(view, (i = R.id.order_summary_details_divider))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineOrderDetailPickUpDetailsWithLocationBinding((ConstraintLayout) view, guidelineA, orderDetailPickUpInfoSingleViewA, orderDetailPickUpInfoSingleViewA2, viewA);
    }

    public static OppDineOrderDetailPickUpDetailsWithLocationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailPickUpDetailsWithLocationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_pick_up_details_with_location, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
