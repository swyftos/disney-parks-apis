package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.animations.LottieAnimationQueueView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderStatusIllustrationLayoutBinding implements a {
    public final LottieAnimationQueueView oppDineOrderStatusLottieQueueView;
    private final LinearLayout rootView;

    private OppDineOrderStatusIllustrationLayoutBinding(LinearLayout linearLayout, LottieAnimationQueueView lottieAnimationQueueView) {
        this.rootView = linearLayout;
        this.oppDineOrderStatusLottieQueueView = lottieAnimationQueueView;
    }

    public static OppDineOrderStatusIllustrationLayoutBinding bind(View view) {
        int i = R.id.opp_dine_order_status_lottie_queue_view;
        LottieAnimationQueueView lottieAnimationQueueView = (LottieAnimationQueueView) b.a(view, i);
        if (lottieAnimationQueueView != null) {
            return new OppDineOrderStatusIllustrationLayoutBinding((LinearLayout) view, lottieAnimationQueueView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderStatusIllustrationLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderStatusIllustrationLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_status_illustration_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
