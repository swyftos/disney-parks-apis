package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CustomDisneyPaymentItemBinding implements a {
    public final TextView disneyGiftCardLabel;
    public final ImageView paymentCardImage;
    public final TextView paymentCardNumber;
    private final ConstraintLayout rootView;

    private CustomDisneyPaymentItemBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2) {
        this.rootView = constraintLayout;
        this.disneyGiftCardLabel = textView;
        this.paymentCardImage = imageView;
        this.paymentCardNumber = textView2;
    }

    public static CustomDisneyPaymentItemBinding bind(View view) {
        int i = R.id.disneyGiftCardLabel;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.paymentCardImage;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.paymentCardNumber;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new CustomDisneyPaymentItemBinding((ConstraintLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomDisneyPaymentItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomDisneyPaymentItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_disney_payment_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
