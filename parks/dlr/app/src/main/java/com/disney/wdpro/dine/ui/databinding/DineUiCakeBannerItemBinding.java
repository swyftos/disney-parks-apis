package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiCakeBannerItemBinding implements a {
    public final HyperionButton callToOrderButton;
    public final FrameLayout dineCelebrationCake;
    public final TextView dineCelebrationCakeAddSubtitle;
    public final ImageView dineCelebrationCakeBgImg;
    public final ImageView dineCelebrationCakeImg;
    public final ImageView dineCelebrationCakeTitle;
    public final TextView learnMoreButton;
    public final ConstraintLayout relativeLayout;
    private final ConstraintLayout rootView;

    private DineUiCakeBannerItemBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, FrameLayout frameLayout, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView2, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.callToOrderButton = hyperionButton;
        this.dineCelebrationCake = frameLayout;
        this.dineCelebrationCakeAddSubtitle = textView;
        this.dineCelebrationCakeBgImg = imageView;
        this.dineCelebrationCakeImg = imageView2;
        this.dineCelebrationCakeTitle = imageView3;
        this.learnMoreButton = textView2;
        this.relativeLayout = constraintLayout2;
    }

    public static DineUiCakeBannerItemBinding bind(View view) {
        int i = R.id.callToOrderButton;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.dine_celebration_cake;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.dine_celebration_cake_add_subtitle;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.dine_celebration_cake_bg_img;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        i = R.id.dine_celebration_cake_img;
                        ImageView imageView2 = (ImageView) b.a(view, i);
                        if (imageView2 != null) {
                            i = R.id.dine_celebration_cake_title;
                            ImageView imageView3 = (ImageView) b.a(view, i);
                            if (imageView3 != null) {
                                i = R.id.learnMoreButton;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    return new DineUiCakeBannerItemBinding(constraintLayout, hyperionButtonA, frameLayout, textView, imageView, imageView2, imageView3, textView2, constraintLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiCakeBannerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiCakeBannerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_cake_banner_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
