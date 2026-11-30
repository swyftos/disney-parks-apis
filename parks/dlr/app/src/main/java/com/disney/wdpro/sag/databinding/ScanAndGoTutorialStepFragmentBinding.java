package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.tutorial.view.ScanAndGoTutorialDotIndicator;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTutorialStepFragmentBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView sagTutorialCopy;
    public final ScanAndGoTutorialDotIndicator sagTutorialDotIndicatorFake;
    public final TextView sagTutorialStep;
    public final LottieAnimationView sagTutorialStepImage;

    private ScanAndGoTutorialStepFragmentBinding(ConstraintLayout constraintLayout, TextView textView, ScanAndGoTutorialDotIndicator scanAndGoTutorialDotIndicator, TextView textView2, LottieAnimationView lottieAnimationView) {
        this.rootView = constraintLayout;
        this.sagTutorialCopy = textView;
        this.sagTutorialDotIndicatorFake = scanAndGoTutorialDotIndicator;
        this.sagTutorialStep = textView2;
        this.sagTutorialStepImage = lottieAnimationView;
    }

    public static ScanAndGoTutorialStepFragmentBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = R.id.sag_tutorial_copy;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.sag_tutorial_dot_indicator_fake;
            ScanAndGoTutorialDotIndicator scanAndGoTutorialDotIndicator = (ScanAndGoTutorialDotIndicator) b.a(view, i);
            if (scanAndGoTutorialDotIndicator != null) {
                i = R.id.sag_tutorial_step;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (lottieAnimationViewA = b.a(view, (i = R.id.sag_tutorial_step_image))) != null) {
                    return new ScanAndGoTutorialStepFragmentBinding((ConstraintLayout) view, textView, scanAndGoTutorialDotIndicator, textView2, lottieAnimationViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ScanAndGoTutorialStepFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScanAndGoTutorialStepFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_and_go_tutorial_step_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
