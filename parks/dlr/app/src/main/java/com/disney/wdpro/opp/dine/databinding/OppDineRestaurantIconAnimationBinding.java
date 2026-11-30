package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantIconAnimationBinding implements a {
    public final FrameLayout oppDineRestaurantIconCircleBackground;
    public final ImageView oppDineRestaurantIconImageView;
    public final LottieAnimationView oppDineRestaurantIconLottieView;
    private final FrameLayout rootView;

    private OppDineRestaurantIconAnimationBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, LottieAnimationView lottieAnimationView) {
        this.rootView = frameLayout;
        this.oppDineRestaurantIconCircleBackground = frameLayout2;
        this.oppDineRestaurantIconImageView = imageView;
        this.oppDineRestaurantIconLottieView = lottieAnimationView;
    }

    public static OppDineRestaurantIconAnimationBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.opp_dine_restaurant_icon_image_view;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null || (lottieAnimationViewA = b.a(view, (i = R.id.opp_dine_restaurant_icon_lottie_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineRestaurantIconAnimationBinding(frameLayout, frameLayout, imageView, lottieAnimationViewA);
    }

    public static OppDineRestaurantIconAnimationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantIconAnimationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_icon_animation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
