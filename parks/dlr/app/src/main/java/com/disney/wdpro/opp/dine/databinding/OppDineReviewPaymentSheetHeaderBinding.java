package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewPaymentSheetHeaderBinding implements a {
    public final TextView paymentHeader;
    private final TextView rootView;

    private OppDineReviewPaymentSheetHeaderBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.paymentHeader = textView2;
    }

    public static OppDineReviewPaymentSheetHeaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new OppDineReviewPaymentSheetHeaderBinding(textView, textView);
    }

    public static OppDineReviewPaymentSheetHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewPaymentSheetHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_payment_sheet_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
