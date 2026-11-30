package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanBalanceItemBinding implements a {
    public final TextView availableText;
    public final TextView balanceText;
    public final ImageView iconImageView;
    public final TextView issuedText;
    public final TextView redeemedText;
    private final LinearLayout rootView;
    public final TextView titleText;

    private OppDinePlanBalanceItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.availableText = textView;
        this.balanceText = textView2;
        this.iconImageView = imageView;
        this.issuedText = textView3;
        this.redeemedText = textView4;
        this.titleText = textView5;
    }

    public static OppDinePlanBalanceItemBinding bind(View view) {
        int i = R.id.available_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.balance_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.icon_image_view;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.issued_text;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.redeemed_text;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.title_text;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                return new OppDinePlanBalanceItemBinding((LinearLayout) view, textView, textView2, imageView, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanBalanceItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanBalanceItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_balance_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
