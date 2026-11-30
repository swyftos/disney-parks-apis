package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineTutorialViewBinding implements a {
    public final Button buttonStartOrder;
    public final Guideline guideline3;
    public final TextView oppDineTutorialDisclaimerText;
    private final ConstraintLayout rootView;
    public final LottieAnimationView tutorialAnimationView;

    private OppDineTutorialViewBinding(ConstraintLayout constraintLayout, Button button, Guideline guideline, TextView textView, LottieAnimationView lottieAnimationView) {
        this.rootView = constraintLayout;
        this.buttonStartOrder = button;
        this.guideline3 = guideline;
        this.oppDineTutorialDisclaimerText = textView;
        this.tutorialAnimationView = lottieAnimationView;
    }

    public static OppDineTutorialViewBinding bind(View view) {
        Guideline guidelineA;
        LottieAnimationView lottieAnimationViewA;
        int i = R.id.button_start_order;
        Button button = (Button) b.a(view, i);
        if (button != null && (guidelineA = b.a(view, (i = R.id.guideline3))) != null) {
            i = R.id.opp_dine_tutorial_disclaimer_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (lottieAnimationViewA = b.a(view, (i = R.id.tutorial_animation_view))) != null) {
                return new OppDineTutorialViewBinding((ConstraintLayout) view, button, guidelineA, textView, lottieAnimationViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineTutorialViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineTutorialViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_tutorial_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
