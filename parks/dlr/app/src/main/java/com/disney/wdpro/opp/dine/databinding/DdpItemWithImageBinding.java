package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class DdpItemWithImageBinding implements a {
    public final LinearLayout cartCardDetailsContainer;
    public final ImageView cartCardProductImage;
    public final LinearLayout cartCardWithImageContainer;
    private final LinearLayout rootView;

    private DdpItemWithImageBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.cartCardDetailsContainer = linearLayout2;
        this.cartCardProductImage = imageView;
        this.cartCardWithImageContainer = linearLayout3;
    }

    public static DdpItemWithImageBinding bind(View view) {
        int i = R.id.cart_card_details_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.cart_card_product_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                return new DdpItemWithImageBinding(linearLayout2, linearLayout, imageView, linearLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DdpItemWithImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DdpItemWithImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ddp_item_with_image, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
