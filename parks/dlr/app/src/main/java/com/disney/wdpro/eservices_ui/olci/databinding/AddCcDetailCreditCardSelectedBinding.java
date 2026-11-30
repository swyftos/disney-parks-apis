package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AddCcDetailCreditCardSelectedBinding implements a {
    public final AppCompatTextView addCcTapToUseDifferentCard;
    public final AppCompatTextView cardNumberExpiration;
    private final ConstraintLayout rootView;

    private AddCcDetailCreditCardSelectedBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.addCcTapToUseDifferentCard = appCompatTextView;
        this.cardNumberExpiration = appCompatTextView2;
    }

    public static AddCcDetailCreditCardSelectedBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.add_cc_tap_to_use_different_card;
        AppCompatTextView appCompatTextViewA2 = b.a(view, i);
        if (appCompatTextViewA2 == null || (appCompatTextViewA = b.a(view, (i = R.id.card_number_expiration))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new AddCcDetailCreditCardSelectedBinding((ConstraintLayout) view, appCompatTextViewA2, appCompatTextViewA);
    }

    public static AddCcDetailCreditCardSelectedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddCcDetailCreditCardSelectedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.add_cc_detail_credit_card_selected, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
