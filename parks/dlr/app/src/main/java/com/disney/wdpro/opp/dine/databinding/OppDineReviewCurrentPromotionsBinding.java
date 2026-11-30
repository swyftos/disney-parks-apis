package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewCurrentPromotionsBinding implements a {
    public final TextView currentPromotionsSeePromotions;
    public final TextView currentPromotionsSeePromotionsIcon;
    private final LinearLayout rootView;

    private OppDineReviewCurrentPromotionsBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.currentPromotionsSeePromotions = textView;
        this.currentPromotionsSeePromotionsIcon = textView2;
    }

    public static OppDineReviewCurrentPromotionsBinding bind(View view) {
        int i = R.id.current_promotions_see_promotions;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.current_promotions_see_promotions_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineReviewCurrentPromotionsBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewCurrentPromotionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewCurrentPromotionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_current_promotions, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
