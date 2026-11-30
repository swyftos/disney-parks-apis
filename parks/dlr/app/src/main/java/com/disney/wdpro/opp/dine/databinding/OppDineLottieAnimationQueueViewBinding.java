package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineLottieAnimationQueueViewBinding implements a {
    public final LottieAnimationView oppDineOrderStatusLottieView;
    private final LinearLayout rootView;

    private OppDineLottieAnimationQueueViewBinding(LinearLayout linearLayout, LottieAnimationView lottieAnimationView) {
        this.rootView = linearLayout;
        this.oppDineOrderStatusLottieView = lottieAnimationView;
    }

    public static OppDineLottieAnimationQueueViewBinding bind(View view) {
        int i = R.id.opp_dine_order_status_lottie_view;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            return new OppDineLottieAnimationQueueViewBinding((LinearLayout) view, lottieAnimationViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineLottieAnimationQueueViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineLottieAnimationQueueViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_lottie_animation_queue_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
