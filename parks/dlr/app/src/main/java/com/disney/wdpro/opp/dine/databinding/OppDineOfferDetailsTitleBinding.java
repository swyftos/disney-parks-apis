package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOfferDetailsTitleBinding implements a {
    public final TextView oppDineOfferTitle;
    private final TextView rootView;

    private OppDineOfferDetailsTitleBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.oppDineOfferTitle = textView2;
    }

    public static OppDineOfferDetailsTitleBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new OppDineOfferDetailsTitleBinding(textView, textView);
    }

    public static OppDineOfferDetailsTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOfferDetailsTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_offer_details_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
