package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ProgressStarbarBinding implements a {
    public final View acrossProgressBarBackground;
    public final LottieProgressStarBinding includes;
    public final MotionLayout innerContainer;
    public final View leftProgressBarBackground;
    public final View rightProgressBarBackground;
    private final ConstraintLayout rootView;
    public final ConstraintLayout starBar;

    private ProgressStarbarBinding(ConstraintLayout constraintLayout, View view, LottieProgressStarBinding lottieProgressStarBinding, MotionLayout motionLayout, View view2, View view3, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.acrossProgressBarBackground = view;
        this.includes = lottieProgressStarBinding;
        this.innerContainer = motionLayout;
        this.leftProgressBarBackground = view2;
        this.rightProgressBarBackground = view3;
        this.starBar = constraintLayout2;
    }

    public static ProgressStarbarBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i = R.id.across_progress_bar_background;
        View viewA4 = b.a(view, i);
        if (viewA4 != null && (viewA = b.a(view, (i = R.id.includes))) != null) {
            LottieProgressStarBinding lottieProgressStarBindingBind = LottieProgressStarBinding.bind(viewA);
            i = R.id.inner_container;
            MotionLayout motionLayoutA = b.a(view, i);
            if (motionLayoutA != null && (viewA2 = b.a(view, (i = R.id.left_progress_bar_background))) != null && (viewA3 = b.a(view, (i = R.id.right_progress_bar_background))) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new ProgressStarbarBinding(constraintLayout, viewA4, lottieProgressStarBindingBind, motionLayoutA, viewA2, viewA3, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ProgressStarbarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ProgressStarbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.progress_starbar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
