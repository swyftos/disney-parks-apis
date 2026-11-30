package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOfferDetailsFooterBinding implements a {
    public final TextView oppDineOfferDetailsFooter;
    private final TextView rootView;

    private OppDineOfferDetailsFooterBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.oppDineOfferDetailsFooter = textView2;
    }

    public static OppDineOfferDetailsFooterBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new OppDineOfferDetailsFooterBinding(textView, textView);
    }

    public static OppDineOfferDetailsFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOfferDetailsFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_offer_details_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
