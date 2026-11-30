package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.dine.mvvm.common.view.PriceView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnItemBinding implements a {
    public final CardView addOnCard;
    public final TextView addOnDescription;
    public final ImageView addOnImage;
    public final CardView addOnImageCard;
    public final TextView addOnName;
    public final PriceView maxAddOnPriceView;
    public final PriceView minAddOnPriceView;
    public final TextView priceRangeSeparator;
    private final CardView rootView;

    private DineUiAddOnItemBinding(CardView cardView, CardView cardView2, TextView textView, ImageView imageView, CardView cardView3, TextView textView2, PriceView priceView, PriceView priceView2, TextView textView3) {
        this.rootView = cardView;
        this.addOnCard = cardView2;
        this.addOnDescription = textView;
        this.addOnImage = imageView;
        this.addOnImageCard = cardView3;
        this.addOnName = textView2;
        this.maxAddOnPriceView = priceView;
        this.minAddOnPriceView = priceView2;
        this.priceRangeSeparator = textView3;
    }

    public static DineUiAddOnItemBinding bind(View view) {
        CardView cardViewA;
        CardView cardView = (CardView) view;
        int i = R.id.addOnDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.addOnImage;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (cardViewA = b.a(view, (i = R.id.addOnImageCard))) != null) {
                i = R.id.addOnName;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.maxAddOnPriceView;
                    PriceView priceView = (PriceView) b.a(view, i);
                    if (priceView != null) {
                        i = R.id.minAddOnPriceView;
                        PriceView priceView2 = (PriceView) b.a(view, i);
                        if (priceView2 != null) {
                            i = R.id.priceRangeSeparator;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                return new DineUiAddOnItemBinding(cardView, cardView, textView, imageView, cardViewA, textView2, priceView, priceView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
