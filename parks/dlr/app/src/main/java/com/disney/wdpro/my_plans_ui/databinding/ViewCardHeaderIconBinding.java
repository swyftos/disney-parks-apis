package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.AnimatedImageView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewCardHeaderIconBinding implements a {
    public final AnimatedImageView ivHeaderIcon;
    private final AnimatedImageView rootView;

    private ViewCardHeaderIconBinding(AnimatedImageView animatedImageView, AnimatedImageView animatedImageView2) {
        this.rootView = animatedImageView;
        this.ivHeaderIcon = animatedImageView2;
    }

    public static ViewCardHeaderIconBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        AnimatedImageView animatedImageView = (AnimatedImageView) view;
        return new ViewCardHeaderIconBinding(animatedImageView, animatedImageView);
    }

    public static ViewCardHeaderIconBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCardHeaderIconBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_card_header_icon, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public AnimatedImageView getRoot() {
        return this.rootView;
    }
}
