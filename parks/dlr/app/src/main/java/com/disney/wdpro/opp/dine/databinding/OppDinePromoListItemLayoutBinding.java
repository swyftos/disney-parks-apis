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
public final class OppDinePromoListItemLayoutBinding implements a {
    public final TextView applyPromoBtn;
    public final View bottomGraySeparator;
    public final TextView promoCodeDescription;
    public final TextView promoDescription;
    public final TextView promoDetailsLink;
    public final TextView promoTitle;
    private final LinearLayout rootView;

    private OppDinePromoListItemLayoutBinding(LinearLayout linearLayout, TextView textView, View view, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.applyPromoBtn = textView;
        this.bottomGraySeparator = view;
        this.promoCodeDescription = textView2;
        this.promoDescription = textView3;
        this.promoDetailsLink = textView4;
        this.promoTitle = textView5;
    }

    public static OppDinePromoListItemLayoutBinding bind(View view) {
        View viewA;
        int i = R.id.apply_promo_btn;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (viewA = b.a(view, (i = R.id.bottom_gray_separator))) != null) {
            i = R.id.promo_code_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.promo_description;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.promo_details_link;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.promo_title;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            return new OppDinePromoListItemLayoutBinding((LinearLayout) view, textView, viewA, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePromoListItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePromoListItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_promo_list_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
