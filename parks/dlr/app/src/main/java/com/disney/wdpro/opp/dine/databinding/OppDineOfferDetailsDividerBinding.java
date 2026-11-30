package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOfferDetailsDividerBinding implements a {
    private final View rootView;

    private OppDineOfferDetailsDividerBinding(View view) {
        this.rootView = view;
    }

    public static OppDineOfferDetailsDividerBinding bind(View view) {
        if (view != null) {
            return new OppDineOfferDetailsDividerBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineOfferDetailsDividerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static OppDineOfferDetailsDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_offer_details_divider, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
