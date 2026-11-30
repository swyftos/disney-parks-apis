package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.sag.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DisneyDiscountDisclaimerItemBinding implements a {
    public final DisneyVisaDiscountDisclaimerView disneyVisaDiscountCartView;
    private final DisneyVisaDiscountDisclaimerView rootView;

    private DisneyDiscountDisclaimerItemBinding(DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView, DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView2) {
        this.rootView = disneyVisaDiscountDisclaimerView;
        this.disneyVisaDiscountCartView = disneyVisaDiscountDisclaimerView2;
    }

    public static DisneyDiscountDisclaimerItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView = (DisneyVisaDiscountDisclaimerView) view;
        return new DisneyDiscountDisclaimerItemBinding(disneyVisaDiscountDisclaimerView, disneyVisaDiscountDisclaimerView);
    }

    public static DisneyDiscountDisclaimerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DisneyDiscountDisclaimerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.disney_discount_disclaimer_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public DisneyVisaDiscountDisclaimerView getRoot() {
        return this.rootView;
    }
}
