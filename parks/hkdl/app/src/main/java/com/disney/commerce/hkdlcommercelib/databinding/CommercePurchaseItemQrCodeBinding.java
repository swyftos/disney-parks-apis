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
public final class CommercePurchaseItemQrCodeBinding implements a {
    public final View gapStart;
    public final ImageView imgQRCode;
    private final LinearLayout rootView;
    public final TextView tvGuest;
    public final TextView tvVID;

    private CommercePurchaseItemQrCodeBinding(LinearLayout linearLayout, View view, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.gapStart = view;
        this.imgQRCode = imageView;
        this.tvGuest = textView;
        this.tvVID = textView2;
    }

    public static CommercePurchaseItemQrCodeBinding bind(View view) {
        int i = R.id.gapStart;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.imgQRCode;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.tvGuest;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tvVID;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new CommercePurchaseItemQrCodeBinding((LinearLayout) view, viewA, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommercePurchaseItemQrCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommercePurchaseItemQrCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_purchase_item_qr_code, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
