package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.util.TextViewWithClickableSpans;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppReviewFooterViewBinding implements a {
    public final TextViewWithClickableSpans oppReviewFooterTncTv;
    private final LinearLayout rootView;

    private OppReviewFooterViewBinding(LinearLayout linearLayout, TextViewWithClickableSpans textViewWithClickableSpans) {
        this.rootView = linearLayout;
        this.oppReviewFooterTncTv = textViewWithClickableSpans;
    }

    public static OppReviewFooterViewBinding bind(View view) {
        int i = R.id.opp_review_footer_tnc_tv;
        TextViewWithClickableSpans textViewWithClickableSpansA = b.a(view, i);
        if (textViewWithClickableSpansA != null) {
            return new OppReviewFooterViewBinding((LinearLayout) view, textViewWithClickableSpansA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppReviewFooterViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppReviewFooterViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_review_footer_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
