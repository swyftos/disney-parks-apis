package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaBasketItemShowtimeBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvLocation;
    public final TextView tvName;
    public final TextView tvSelectedTime;

    private CommerceDpaBasketItemShowtimeBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.tvLocation = textView;
        this.tvName = textView2;
        this.tvSelectedTime = textView3;
    }

    public static CommerceDpaBasketItemShowtimeBinding bind(View view) {
        int i = R.id.tvLocation;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tvName;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.tvSelectedTime;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new CommerceDpaBasketItemShowtimeBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceDpaBasketItemShowtimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaBasketItemShowtimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_basket_item_showtime, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
