package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceMyPurchaseItemBinding implements a {
    public final ImageView imageView;
    private final LinearLayout rootView;
    public final TextView tvDescription;
    public final TextView tvLocation;
    public final TextView tvName;
    public final View vSeparatorTop;

    private CommerceMyPurchaseItemBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, View view) {
        this.rootView = linearLayout;
        this.imageView = imageView;
        this.tvDescription = textView;
        this.tvLocation = textView2;
        this.tvName = textView3;
        this.vSeparatorTop = view;
    }

    public static CommerceMyPurchaseItemBinding bind(View view) {
        View viewA;
        int i = R.id.imageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.tvDescription;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tvLocation;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tvName;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null && (viewA = b.a(view, (i = R.id.vSeparatorTop))) != null) {
                        return new CommerceMyPurchaseItemBinding((LinearLayout) view, imageView, textView, textView2, textView3, viewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceMyPurchaseItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceMyPurchaseItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_my_purchase_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
