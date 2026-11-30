package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m implements s9.a {
    public final FrameLayout oppDineRestaurantIconCircleBackground;
    public final ImageView oppDineRestaurantIconImageView;
    public final LottieAnimationView oppDineRestaurantIconLottieView;
    private final FrameLayout rootView;

    private m(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, LottieAnimationView lottieAnimationView) {
        this.rootView = frameLayout;
        this.oppDineRestaurantIconCircleBackground = frameLayout2;
        this.oppDineRestaurantIconImageView = imageView;
        this.oppDineRestaurantIconLottieView = lottieAnimationView;
    }

    public static m a(View view) {
        LottieAnimationView lottieAnimationViewA;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = rx.f.opp_dine_restaurant_icon_image_view;
        ImageView imageView = (ImageView) s9.b.a(view, i);
        if (imageView == null || (lottieAnimationViewA = s9.b.a(view, (i = rx.f.opp_dine_restaurant_icon_lottie_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new m(frameLayout, frameLayout, imageView, lottieAnimationViewA);
    }

    public static m c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_restaurant_icon_animation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
