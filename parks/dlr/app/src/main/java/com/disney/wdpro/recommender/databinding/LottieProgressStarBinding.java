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
public final class LottieProgressStarBinding implements a {
    public final LottieAnimationView lottieProgressStar;
    private final ConstraintLayout rootView;

    private LottieProgressStarBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView) {
        this.rootView = constraintLayout;
        this.lottieProgressStar = lottieAnimationView;
    }

    public static LottieProgressStarBinding bind(View view) {
        int i = R.id.lottie_progress_star;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            return new LottieProgressStarBinding((ConstraintLayout) view, lottieAnimationViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LottieProgressStarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LottieProgressStarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.lottie_progress_star, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
