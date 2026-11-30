package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class LandingHeaderImageWdwBinding implements a {
    public final ImageView landingHeaderImage;
    private final LinearLayout rootView;

    private LandingHeaderImageWdwBinding(LinearLayout linearLayout, ImageView imageView) {
        this.rootView = linearLayout;
        this.landingHeaderImage = imageView;
    }

    public static LandingHeaderImageWdwBinding bind(View view) {
        int i = R.id.landingHeaderImage;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            return new LandingHeaderImageWdwBinding((LinearLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LandingHeaderImageWdwBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LandingHeaderImageWdwBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.landing_header_image_wdw, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
