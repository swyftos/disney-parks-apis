package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.google.android.material.card.MaterialCardView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGenieOnboardingBinding implements a {
    public final ImageView onboardingImageView;
    public final ConstraintLayout onboardingLayoutCL;
    public final ImageView onboardingLinkIconImageView;
    public final TextView onboardingLinkTextView;
    public final MaterialCardView onboardingTileCardView;
    public final TextView onboardingTitleTextView;
    private final ConstraintLayout rootView;

    private OrionGenieOnboardingBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView, MaterialCardView materialCardView, TextView textView2) {
        this.rootView = constraintLayout;
        this.onboardingImageView = imageView;
        this.onboardingLayoutCL = constraintLayout2;
        this.onboardingLinkIconImageView = imageView2;
        this.onboardingLinkTextView = textView;
        this.onboardingTileCardView = materialCardView;
        this.onboardingTitleTextView = textView2;
    }

    public static OrionGenieOnboardingBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        MaterialCardView materialCardViewA;
        int i = R.id.onboardingImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (constraintLayoutA = b.a(view, (i = R.id.onboardingLayoutCL))) != null) {
            i = R.id.onboardingLinkIconImageView;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.onboardingLinkTextView;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (materialCardViewA = b.a(view, (i = R.id.onboardingTileCardView))) != null) {
                    i = R.id.onboardingTitleTextView;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new OrionGenieOnboardingBinding((ConstraintLayout) view, imageView, constraintLayoutA, imageView2, textView, materialCardViewA, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionGenieOnboardingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionGenieOnboardingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_genie_onboarding, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
