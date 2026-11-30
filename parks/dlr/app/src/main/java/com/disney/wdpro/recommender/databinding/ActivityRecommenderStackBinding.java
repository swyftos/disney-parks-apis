package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ActivityRecommenderStackBinding implements a {
    public final FrameLayout backgroundFrame;
    public final FrameLayout fragmentContainer;
    public final FrameLayout lottieLamp;
    public final FrameLayout lottieLoader;
    public final FrameLayout peekViewModelContainer;
    private final RelativeLayout rootView;
    public final FrameLayout welcomeFragmentContainer;

    private ActivityRecommenderStackBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, FrameLayout frameLayout6) {
        this.rootView = relativeLayout;
        this.backgroundFrame = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.lottieLamp = frameLayout3;
        this.lottieLoader = frameLayout4;
        this.peekViewModelContainer = frameLayout5;
        this.welcomeFragmentContainer = frameLayout6;
    }

    public static ActivityRecommenderStackBinding bind(View view) {
        int i = R.id.backgroundFrame;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                i = R.id.lottie_lamp;
                FrameLayout frameLayout3 = (FrameLayout) b.a(view, i);
                if (frameLayout3 != null) {
                    i = R.id.lottie_loader;
                    FrameLayout frameLayout4 = (FrameLayout) b.a(view, i);
                    if (frameLayout4 != null) {
                        i = R.id.peek_view_model_container;
                        FrameLayout frameLayout5 = (FrameLayout) b.a(view, i);
                        if (frameLayout5 != null) {
                            i = R.id.welcome_fragment_container;
                            FrameLayout frameLayout6 = (FrameLayout) b.a(view, i);
                            if (frameLayout6 != null) {
                                return new ActivityRecommenderStackBinding((RelativeLayout) view, frameLayout, frameLayout2, frameLayout3, frameLayout4, frameLayout5, frameLayout6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityRecommenderStackBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRecommenderStackBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_recommender_stack, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
