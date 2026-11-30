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
public final class LayoutScanngoMyBagStoreHeaderBinding implements a {
    public final ConstraintLayout emptyBagLayout;
    private final ConstraintLayout rootView;
    public final ImageView storeHeaderBackground;
    public final TextView storeLocation;
    public final TextView storeName;

    private LayoutScanngoMyBagStoreHeaderBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.emptyBagLayout = constraintLayout2;
        this.storeHeaderBackground = imageView;
        this.storeLocation = textView;
        this.storeName = textView2;
    }

    public static LayoutScanngoMyBagStoreHeaderBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.storeHeaderBackground;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.storeLocation;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.storeName;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new LayoutScanngoMyBagStoreHeaderBinding(constraintLayout, constraintLayout, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutScanngoMyBagStoreHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutScanngoMyBagStoreHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_scanngo_my_bag_store_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
