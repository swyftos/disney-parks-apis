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
public final class CommerceDpaCardVerticalBinding implements a {
    public final CardView card;
    public final ImageView imageView;
    private final LinearLayout rootView;
    public final TextView tvLocation;
    public final TextView tvName;
    public final TextView tvPackages;
    public final TextView tvPrice;

    private CommerceDpaCardVerticalBinding(LinearLayout linearLayout, CardView cardView, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.card = cardView;
        this.imageView = imageView;
        this.tvLocation = textView;
        this.tvName = textView2;
        this.tvPackages = textView3;
        this.tvPrice = textView4;
    }

    public static CommerceDpaCardVerticalBinding bind(View view) {
        int i = R.id.card;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null) {
            i = R.id.imageView;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.tvLocation;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tvName;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tvPackages;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tvPrice;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new CommerceDpaCardVerticalBinding((LinearLayout) view, cardViewA, imageView, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceDpaCardVerticalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaCardVerticalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_card_vertical, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
