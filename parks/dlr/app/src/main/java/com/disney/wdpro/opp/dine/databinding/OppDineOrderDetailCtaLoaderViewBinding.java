package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailCtaLoaderViewBinding implements a {
    public final TextView oppDineOrderCancelCta;
    public final TextView oppDineOrderChangeArrivalWindowCta;
    public final Button oppDineOrderStateTransitionCta;
    public final LinearLayout oppOrderDetailsCtaContainer;
    private final LinearLayout rootView;

    private OppDineOrderDetailCtaLoaderViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, Button button, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.oppDineOrderCancelCta = textView;
        this.oppDineOrderChangeArrivalWindowCta = textView2;
        this.oppDineOrderStateTransitionCta = button;
        this.oppOrderDetailsCtaContainer = linearLayout2;
    }

    public static OppDineOrderDetailCtaLoaderViewBinding bind(View view) {
        int i = R.id.opp_dine_order_cancel_cta;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_order_change_arrival_window_cta;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_order_state_transition_cta;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    return new OppDineOrderDetailCtaLoaderViewBinding(linearLayout, textView, textView2, button, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailCtaLoaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCtaLoaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cta_loader_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
