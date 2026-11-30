package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.views.AnimatedImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityFinderBinding implements ViewBinding {
    private final View rootView;
    public final AnimatedImageView splashAnimatedImageView;
    public final TextView splashSubtitleView;
    public final FrameLayout tabs;
    public final TextView txtSkip;

    private ActivityFinderBinding(View view, AnimatedImageView animatedImageView, TextView textView, FrameLayout frameLayout, TextView textView2) {
        this.rootView = view;
        this.splashAnimatedImageView = animatedImageView;
        this.splashSubtitleView = textView;
        this.tabs = frameLayout;
        this.txtSkip = textView2;
    }

    public static ActivityFinderBinding bind(View view) {
        int i = R.id.splash_animated_image_view;
        AnimatedImageView animatedImageView = (AnimatedImageView) ViewBindings.findChildViewById(view, i);
        if (animatedImageView != null) {
            i = R.id.splash_subtitle_view;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tabs;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.txt_skip;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new ActivityFinderBinding(view, animatedImageView, textView, frameLayout, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityFinderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.activity_finder, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
