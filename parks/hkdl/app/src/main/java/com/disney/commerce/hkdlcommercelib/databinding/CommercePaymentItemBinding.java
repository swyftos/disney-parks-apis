package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommercePaymentItemBinding implements a {
    public final CardView card;
    public final ImageView imgPayment;
    private final LinearLayout rootView;
    public final TextView tvPayment;

    private CommercePaymentItemBinding(LinearLayout linearLayout, CardView cardView, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.card = cardView;
        this.imgPayment = imageView;
        this.tvPayment = textView;
    }

    public static CommercePaymentItemBinding bind(View view) {
        int i = R.id.card;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null) {
            i = R.id.imgPayment;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.tvPayment;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new CommercePaymentItemBinding((LinearLayout) view, cardViewA, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommercePaymentItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommercePaymentItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_payment_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
