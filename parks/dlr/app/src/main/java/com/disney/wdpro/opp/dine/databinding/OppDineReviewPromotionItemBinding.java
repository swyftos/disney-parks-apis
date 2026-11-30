package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewPromotionItemBinding implements a {
    public final RelativeLayout containerPromotionItem;
    public final DisneyCheckBox promotionCheckBox;
    public final TextView promotionCode;
    public final TextView promotionDescription;
    public final TextView promotionDetailsLink;
    private final RelativeLayout rootView;

    private OppDineReviewPromotionItemBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, DisneyCheckBox disneyCheckBox, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.containerPromotionItem = relativeLayout2;
        this.promotionCheckBox = disneyCheckBox;
        this.promotionCode = textView;
        this.promotionDescription = textView2;
        this.promotionDetailsLink = textView3;
    }

    public static OppDineReviewPromotionItemBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.promotion_check_box;
        DisneyCheckBox disneyCheckBoxA = b.a(view, i);
        if (disneyCheckBoxA != null) {
            i = R.id.promotion_code;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.promotion_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.promotion_details_link;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineReviewPromotionItemBinding(relativeLayout, relativeLayout, disneyCheckBoxA, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewPromotionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewPromotionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_promotion_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
