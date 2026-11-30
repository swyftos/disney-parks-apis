package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOrderSummarySectionDetailsBinding implements a {
    public final TextView expeditedAccessTitleTextView;
    public final TextView guestPricingTextView;
    public final TextView importantDetailsTextView;
    public final TextView parkNameTextView;
    public final TextView redeemTextView;
    private final ConstraintLayout rootView;
    public final TextView validOnTextView;

    private OrionOrderSummarySectionDetailsBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.expeditedAccessTitleTextView = textView;
        this.guestPricingTextView = textView2;
        this.importantDetailsTextView = textView3;
        this.parkNameTextView = textView4;
        this.redeemTextView = textView5;
        this.validOnTextView = textView6;
    }

    public static OrionOrderSummarySectionDetailsBinding bind(View view) {
        int i = R.id.expeditedAccessTitleTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.guestPricingTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.importantDetailsTextView;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.parkNameTextView;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.redeemTextView;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.validOnTextView;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null) {
                                return new OrionOrderSummarySectionDetailsBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionOrderSummarySectionDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionOrderSummarySectionDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_order_summary_section_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
