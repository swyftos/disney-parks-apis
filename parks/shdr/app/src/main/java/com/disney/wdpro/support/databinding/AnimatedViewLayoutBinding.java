package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.CroppableVideoView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class AnimatedViewLayoutBinding implements ViewBinding {
    public final ImageView animatedViewGifImageView;
    public final LottieAnimationView animatedViewLottieView;
    public final ImageView animatedViewStaticImageView;
    public final CroppableVideoView animatedViewVideoView;
    private final View rootView;

    private AnimatedViewLayoutBinding(View view, ImageView imageView, LottieAnimationView lottieAnimationView, ImageView imageView2, CroppableVideoView croppableVideoView) {
        this.rootView = view;
        this.animatedViewGifImageView = imageView;
        this.animatedViewLottieView = lottieAnimationView;
        this.animatedViewStaticImageView = imageView2;
        this.animatedViewVideoView = croppableVideoView;
    }

    public static AnimatedViewLayoutBinding bind(View view) {
        int i = R.id.animated_view_gif_image_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.animated_view_lottie_view;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
            if (lottieAnimationView != null) {
                i = R.id.animated_view_static_image_view;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.animated_view_video_view;
                    CroppableVideoView croppableVideoView = (CroppableVideoView) ViewBindings.findChildViewById(view, i);
                    if (croppableVideoView != null) {
                        return new AnimatedViewLayoutBinding(view, imageView, lottieAnimationView, imageView2, croppableVideoView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AnimatedViewLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.animated_view_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
