package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemAddItemApCommerceBinding implements a {
    public final RelativeLayout addGuestLayout;
    public final TextView addItemButton;
    public final LinearLayout addItemButtonLayout;
    public final View headerTopLine;
    public final ImageView imagePlus;
    private final RelativeLayout rootView;

    private ItemAddItemApCommerceBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, LinearLayout linearLayout, View view, ImageView imageView) {
        this.rootView = relativeLayout;
        this.addGuestLayout = relativeLayout2;
        this.addItemButton = textView;
        this.addItemButtonLayout = linearLayout;
        this.headerTopLine = view;
        this.imagePlus = imageView;
    }

    public static ItemAddItemApCommerceBinding bind(View view) {
        View viewA;
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.add_item_button;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.add_item_button_layout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (viewA = b.a(view, (i = R.id.header_top_line))) != null) {
                i = R.id.image_plus;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    return new ItemAddItemApCommerceBinding(relativeLayout, relativeLayout, textView, linearLayout, viewA, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAddItemApCommerceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAddItemApCommerceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_add_item_ap_commerce, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
