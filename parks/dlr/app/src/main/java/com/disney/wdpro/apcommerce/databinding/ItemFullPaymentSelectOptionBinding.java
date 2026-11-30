package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemFullPaymentSelectOptionBinding implements a {
    public final RelativeLayout layoutPayFull;
    public final RadioButton radiobuttonAnnualPayment;
    private final RelativeLayout rootView;
    public final TextView textviewAnnualPrice;
    public final TextView textviewFullLongDescription;

    private ItemFullPaymentSelectOptionBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RadioButton radioButton, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.layoutPayFull = relativeLayout2;
        this.radiobuttonAnnualPayment = radioButton;
        this.textviewAnnualPrice = textView;
        this.textviewFullLongDescription = textView2;
    }

    public static ItemFullPaymentSelectOptionBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.radiobutton_annual_payment;
        RadioButton radioButton = (RadioButton) b.a(view, i);
        if (radioButton != null) {
            i = R.id.textview_annual_price;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.textview_full_long_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new ItemFullPaymentSelectOptionBinding(relativeLayout, relativeLayout, radioButton, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemFullPaymentSelectOptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFullPaymentSelectOptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_full_payment_select_option, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
