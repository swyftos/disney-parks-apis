package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.support.views.AnimatedImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityLuckyDrawAnimationBinding implements ViewBinding {
    public final AnimatedImageView luckyDrawAnimatedImageView;
    private final FrameLayout rootView;

    private ActivityLuckyDrawAnimationBinding(FrameLayout frameLayout, AnimatedImageView animatedImageView) {
        this.rootView = frameLayout;
        this.luckyDrawAnimatedImageView = animatedImageView;
    }

    public static ActivityLuckyDrawAnimationBinding bind(View view) {
        int i = R.id.lucky_draw_animated_image_view;
        AnimatedImageView animatedImageView = (AnimatedImageView) ViewBindings.findChildViewById(view, i);
        if (animatedImageView != null) {
            return new ActivityLuckyDrawAnimationBinding((FrameLayout) view, animatedImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityLuckyDrawAnimationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLuckyDrawAnimationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_lucky_draw_animation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
