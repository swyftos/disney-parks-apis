package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class LayoutScanngoPastPurchasesEmptyBinding implements a {
    public final ConstraintLayout emptyBagLayout;
    public final TextView emptyBagMessage;
    public final ImageView emptyCardImage;
    private final ConstraintLayout rootView;
    public final TextView title;

    private LayoutScanngoPastPurchasesEmptyBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, TextView textView2) {
        this.rootView = constraintLayout;
        this.emptyBagLayout = constraintLayout2;
        this.emptyBagMessage = textView;
        this.emptyCardImage = imageView;
        this.title = textView2;
    }

    public static LayoutScanngoPastPurchasesEmptyBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.emptyBagMessage;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.emptyCardImage;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new LayoutScanngoPastPurchasesEmptyBinding(constraintLayout, constraintLayout, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutScanngoPastPurchasesEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutScanngoPastPurchasesEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_scanngo_past_purchases_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
