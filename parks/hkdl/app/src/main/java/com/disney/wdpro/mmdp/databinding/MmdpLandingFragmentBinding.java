package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLandingFragmentBinding implements a {
    public final RecyclerView featureListRecyclerView;
    public final LottieAnimationView landingLottieAnimationView;
    public final TextView landingTitleTv;
    public final ImageButton mmdpLandingCancelImg;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollViewContainer;

    private MmdpLandingFragmentBinding(NestedScrollView nestedScrollView, RecyclerView recyclerView, LottieAnimationView lottieAnimationView, TextView textView, ImageButton imageButton, NestedScrollView nestedScrollView2) {
        this.rootView = nestedScrollView;
        this.featureListRecyclerView = recyclerView;
        this.landingLottieAnimationView = lottieAnimationView;
        this.landingTitleTv = textView;
        this.mmdpLandingCancelImg = imageButton;
        this.scrollViewContainer = nestedScrollView2;
    }

    public static MmdpLandingFragmentBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = R.id.featureListRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null && (lottieAnimationViewA = b.a(view, (i = R.id.landingLottieAnimationView))) != null) {
            i = R.id.landingTitleTv;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.mmdpLandingCancelImg;
                ImageButton imageButton = (ImageButton) b.a(view, i);
                if (imageButton != null) {
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    return new MmdpLandingFragmentBinding(nestedScrollView, recyclerViewA, lottieAnimationViewA, textView, imageButton, nestedScrollView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpLandingFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpLandingFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_landing_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
