package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.AspectRatioImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCartUpsellItemBinding implements a {
    public final CardView cartUpsellCard;
    public final AspectRatioImageView cartUpsellImage;
    public final TextView cartUpsellItemForwardArrow;
    public final TextView cartUpsellItemPrice;
    public final TextView cartUpsellItemProductName;
    public final TextView cartUpsellItemTitle;
    public final TextView cartUpsellPriceCents;
    public final View graySeparator;
    private final FrameLayout rootView;

    private OppDineCartUpsellItemBinding(FrameLayout frameLayout, CardView cardView, AspectRatioImageView aspectRatioImageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view) {
        this.rootView = frameLayout;
        this.cartUpsellCard = cardView;
        this.cartUpsellImage = aspectRatioImageView;
        this.cartUpsellItemForwardArrow = textView;
        this.cartUpsellItemPrice = textView2;
        this.cartUpsellItemProductName = textView3;
        this.cartUpsellItemTitle = textView4;
        this.cartUpsellPriceCents = textView5;
        this.graySeparator = view;
    }

    public static OppDineCartUpsellItemBinding bind(View view) {
        AspectRatioImageView aspectRatioImageViewA;
        View viewA;
        int i = R.id.cart_upsell_card;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null && (aspectRatioImageViewA = b.a(view, (i = R.id.cart_upsell_image))) != null) {
            i = R.id.cart_upsell_item_forward_arrow;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.cart_upsell_item_price;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.cart_upsell_item_product_name;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.cart_upsell_item_title;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.cart_upsell_price_cents;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null && (viewA = b.a(view, (i = R.id.gray_separator))) != null) {
                                return new OppDineCartUpsellItemBinding((FrameLayout) view, cardViewA, aspectRatioImageViewA, textView, textView2, textView3, textView4, textView5, viewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineCartUpsellItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCartUpsellItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_cart_upsell_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
