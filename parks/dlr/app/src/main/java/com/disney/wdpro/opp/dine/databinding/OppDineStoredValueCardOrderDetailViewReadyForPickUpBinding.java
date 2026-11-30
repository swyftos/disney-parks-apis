package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineStoredValueCardOrderDetailViewReadyForPickUpBinding implements a {
    public final ConstraintLayout container;
    public final View divider;
    private final ConstraintLayout rootView;
    public final TextView svcAmountCharged;
    public final TextView svcSubtitle;
    public final TextView svcTitle;

    private OppDineStoredValueCardOrderDetailViewReadyForPickUpBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.divider = view;
        this.svcAmountCharged = textView;
        this.svcSubtitle = textView2;
        this.svcTitle = textView3;
    }

    public static OppDineStoredValueCardOrderDetailViewReadyForPickUpBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.svc_amount_charged;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.svc_subtitle;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.svc_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineStoredValueCardOrderDetailViewReadyForPickUpBinding(constraintLayout, constraintLayout, viewA, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineStoredValueCardOrderDetailViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineStoredValueCardOrderDetailViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_stored_value_card_order_detail_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
