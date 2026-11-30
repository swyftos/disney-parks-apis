package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class LottieTransitionAnimationsFragmentBinding implements a {
    public final LottieAnimationView animationView;
    public final ProgressStarbarBinding includes;
    private final ConstraintLayout rootView;

    private LottieTransitionAnimationsFragmentBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, ProgressStarbarBinding progressStarbarBinding) {
        this.rootView = constraintLayout;
        this.animationView = lottieAnimationView;
        this.includes = progressStarbarBinding;
    }

    public static LottieTransitionAnimationsFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.animation_view;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA == null || (viewA = b.a(view, (i = R.id.includes))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new LottieTransitionAnimationsFragmentBinding((ConstraintLayout) view, lottieAnimationViewA, ProgressStarbarBinding.bind(viewA));
    }

    public static LottieTransitionAnimationsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LottieTransitionAnimationsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.lottie_transition_animations_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
