package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineVisaBannerBinding implements a {
    public final View divider;
    public final DisneyVisaDiscountDisclaimerView oppReviewDisclaimerView;
    private final ConstraintLayout rootView;

    private OppDineVisaBannerBinding(ConstraintLayout constraintLayout, View view, DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.oppReviewDisclaimerView = disneyVisaDiscountDisclaimerView;
    }

    public static OppDineVisaBannerBinding bind(View view) {
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerViewA;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA == null || (disneyVisaDiscountDisclaimerViewA = b.a(view, (i = R.id.opp_review_disclaimer_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineVisaBannerBinding((ConstraintLayout) view, viewA, disneyVisaDiscountDisclaimerViewA);
    }

    public static OppDineVisaBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineVisaBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_visa_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
