package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutAddOnGradientBinding implements a {
    public final FrameLayout addOnGradientFrame;
    public final ImageView addOnGradientLayer;
    private final FrameLayout rootView;

    private LayoutAddOnGradientBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView) {
        this.rootView = frameLayout;
        this.addOnGradientFrame = frameLayout2;
        this.addOnGradientLayer = imageView;
    }

    public static LayoutAddOnGradientBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.addOnGradientLayer;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            return new LayoutAddOnGradientBinding(frameLayout, frameLayout, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutAddOnGradientBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutAddOnGradientBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_add_on_gradient, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
