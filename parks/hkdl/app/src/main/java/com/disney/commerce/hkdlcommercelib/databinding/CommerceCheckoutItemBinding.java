package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCheckoutItemBinding implements a {
    public final ImageView deleteButton;
    public final TextView name;
    public final LinearLayout nameContainer;
    public final TextView optionItems;
    public final TextView price;
    private final LinearLayout rootView;
    public final SelectQuantityButton selectQuantity;
    public final ImageView thumbnail;
    public final TextView updateItem;
    public final LinearLayout viewContainer;

    private CommerceCheckoutItemBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, SelectQuantityButton selectQuantityButton, ImageView imageView2, TextView textView4, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.deleteButton = imageView;
        this.name = textView;
        this.nameContainer = linearLayout2;
        this.optionItems = textView2;
        this.price = textView3;
        this.selectQuantity = selectQuantityButton;
        this.thumbnail = imageView2;
        this.updateItem = textView4;
        this.viewContainer = linearLayout3;
    }

    public static CommerceCheckoutItemBinding bind(View view) {
        SelectQuantityButton selectQuantityButtonA;
        int i = R.id.deleteButton;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.name;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.nameContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.optionItems;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.price;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null && (selectQuantityButtonA = b.a(view, (i = R.id.selectQuantity))) != null) {
                            i = R.id.thumbnail;
                            ImageView imageView2 = (ImageView) b.a(view, i);
                            if (imageView2 != null) {
                                i = R.id.updateItem;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) view;
                                    return new CommerceCheckoutItemBinding(linearLayout2, imageView, textView, linearLayout, textView2, textView3, selectQuantityButtonA, imageView2, textView4, linearLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceCheckoutItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCheckoutItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_checkout_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
