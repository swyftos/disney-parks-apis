package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class MyPromotionCardBinding implements ViewBinding {
    public final CardView contentRoot;
    public final CardView promotionCard;
    public final ImageView promotionCloseIcon;
    public final TextView promotionDescription;
    public final ImageView promotionImageView;
    public final TextView promotionLookMore;
    public final TextView promotionTitle;
    private final CardView rootView;

    private MyPromotionCardBinding(CardView cardView, CardView cardView2, CardView cardView3, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.contentRoot = cardView2;
        this.promotionCard = cardView3;
        this.promotionCloseIcon = imageView;
        this.promotionDescription = textView;
        this.promotionImageView = imageView2;
        this.promotionLookMore = textView2;
        this.promotionTitle = textView3;
    }

    public static MyPromotionCardBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.promotionCard;
        CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView2 != null) {
            i = R.id.promotionCloseIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.promotionDescription;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.promotionImageView;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.promotionLookMore;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.promotionTitle;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new MyPromotionCardBinding(cardView, cardView, cardView2, imageView, textView, imageView2, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyPromotionCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyPromotionCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.my_promotion_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }
}
