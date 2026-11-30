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
public final class OppDineProgressBarBinding implements a {
    public final LottieAnimationView oppDineOrderStatusProgressBarLottieView;
    private final LinearLayout rootView;

    private OppDineProgressBarBinding(LinearLayout linearLayout, LottieAnimationView lottieAnimationView) {
        this.rootView = linearLayout;
        this.oppDineOrderStatusProgressBarLottieView = lottieAnimationView;
    }

    public static OppDineProgressBarBinding bind(View view) {
        int i = R.id.opp_dine_order_status_progress_bar_lottie_view;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            return new OppDineProgressBarBinding((LinearLayout) view, lottieAnimationViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineProgressBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProgressBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_progress_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
