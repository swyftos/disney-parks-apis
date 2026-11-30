package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CustomDisneyUnevenPriceBinding implements a {
    public final TextView dollarIcon;
    public final TextView priceCents;
    public final TextView priceWholeNumbers;
    private final View rootView;

    private CustomDisneyUnevenPriceBinding(View view, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = view;
        this.dollarIcon = textView;
        this.priceCents = textView2;
        this.priceWholeNumbers = textView3;
    }

    public static CustomDisneyUnevenPriceBinding bind(View view) {
        int i = R.id.dollarIcon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.priceCents;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.priceWholeNumbers;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new CustomDisneyUnevenPriceBinding(view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomDisneyUnevenPriceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.custom_disney_uneven_price, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
