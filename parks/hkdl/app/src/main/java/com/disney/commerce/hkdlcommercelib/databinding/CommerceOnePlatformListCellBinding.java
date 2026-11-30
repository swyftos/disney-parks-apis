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
public final class CommerceOnePlatformListCellBinding implements a {
    public final ImageView imageView;
    public final TextView productDesc;
    public final LinearLayout productLayout;
    public final TextView productName;
    public final TextView productPrice;
    public final TextView productUnit;
    private final LinearLayout rootView;
    public final TextView selectButton;
    public final ImageView selectButtonAdd;
    public final LinearLayout viewContainer;

    private CommerceOnePlatformListCellBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ImageView imageView2, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.imageView = imageView;
        this.productDesc = textView;
        this.productLayout = linearLayout2;
        this.productName = textView2;
        this.productPrice = textView3;
        this.productUnit = textView4;
        this.selectButton = textView5;
        this.selectButtonAdd = imageView2;
        this.viewContainer = linearLayout3;
    }

    public static CommerceOnePlatformListCellBinding bind(View view) {
        int i = R.id.imageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.productDesc;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.productLayout;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.productName;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.productPrice;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.productUnit;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.selectButton;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    i = R.id.selectButtonAdd;
                                    ImageView imageView2 = (ImageView) b.a(view, i);
                                    if (imageView2 != null) {
                                        LinearLayout linearLayout2 = (LinearLayout) view;
                                        return new CommerceOnePlatformListCellBinding(linearLayout2, imageView, textView, linearLayout, textView2, textView3, textView4, textView5, imageView2, linearLayout2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceOnePlatformListCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOnePlatformListCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_one_platform_list_cell, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
