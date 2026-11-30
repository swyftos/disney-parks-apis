package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.OppDineFloatLabelTextField;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewPromoCodesBinding implements a {
    public final LinearLayout constraintLayout;
    public final TextView oppDineReviewPromoCodesTitleTextView;
    public final OppDineFloatLabelTextField promoCodeInput;
    private final LinearLayout rootView;
    public final TextView stackErrorMessage;

    private OppDineReviewPromoCodesBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, OppDineFloatLabelTextField oppDineFloatLabelTextField, TextView textView2) {
        this.rootView = linearLayout;
        this.constraintLayout = linearLayout2;
        this.oppDineReviewPromoCodesTitleTextView = textView;
        this.promoCodeInput = oppDineFloatLabelTextField;
        this.stackErrorMessage = textView2;
    }

    public static OppDineReviewPromoCodesBinding bind(View view) {
        OppDineFloatLabelTextField oppDineFloatLabelTextFieldA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.opp_dine_review_promo_codes_title_text_view;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (oppDineFloatLabelTextFieldA = b.a(view, (i = R.id.promo_code_input))) != null) {
            i = R.id.stack_error_message;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineReviewPromoCodesBinding(linearLayout, linearLayout, textView, oppDineFloatLabelTextFieldA, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewPromoCodesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewPromoCodesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_promo_codes, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
