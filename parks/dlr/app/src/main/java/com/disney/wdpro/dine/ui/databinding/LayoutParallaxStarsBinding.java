package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutParallaxStarsBinding implements a {
    private final ConstraintLayout rootView;
    public final ImageView starsLeft;
    public final ImageView starsRight;

    private LayoutParallaxStarsBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2) {
        this.rootView = constraintLayout;
        this.starsLeft = imageView;
        this.starsRight = imageView2;
    }

    public static LayoutParallaxStarsBinding bind(View view) {
        int i = R.id.starsLeft;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.starsRight;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                return new LayoutParallaxStarsBinding((ConstraintLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutParallaxStarsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutParallaxStarsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_parallax_stars, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
