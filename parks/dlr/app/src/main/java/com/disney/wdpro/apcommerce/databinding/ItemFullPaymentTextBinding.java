package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemFullPaymentTextBinding implements a {
    public final RelativeLayout layoutPayTotal;
    private final RelativeLayout rootView;
    public final TextView textViewTotalPayment;
    public final TextView textviewFullLongDescription;
    public final TextView textviewTotalPrice;

    private ItemFullPaymentTextBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.layoutPayTotal = relativeLayout2;
        this.textViewTotalPayment = textView;
        this.textviewFullLongDescription = textView2;
        this.textviewTotalPrice = textView3;
    }

    public static ItemFullPaymentTextBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.textView_total_payment;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.textview_full_long_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.textview_total_price;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new ItemFullPaymentTextBinding(relativeLayout, relativeLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemFullPaymentTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFullPaymentTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_full_payment_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
