package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ActivitySelfEncodeStartBinding implements a {
    public final AppCompatTextView errorInline;
    private final ConstraintLayout rootView;
    public final AppCompatImageView seAlertImage;
    public final LinearLayout seLinearEligible;
    public final LinearLayout seLinearImages;
    public final LottieAnimationView seLottieScanAnimation;
    public final AppCompatImageView seScanImage;
    public final AppCompatTextView startAdditionalInfo;
    public final AppCompatTextView startDescription;
    public final LinearLayout startStepOne;
    public final LinearLayout startStepTwo;
    public final AppCompatTextView startTitle;
    public final ImageView stepOneIcon;
    public final TextView stepOneText;
    public final ImageView stepTwoIcon;
    public final TextView stepTwoText;
    public final Group stepsGroup;

    private ActivitySelfEncodeStartBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, LinearLayout linearLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, LinearLayout linearLayout3, LinearLayout linearLayout4, AppCompatTextView appCompatTextView4, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, Group group) {
        this.rootView = constraintLayout;
        this.errorInline = appCompatTextView;
        this.seAlertImage = appCompatImageView;
        this.seLinearEligible = linearLayout;
        this.seLinearImages = linearLayout2;
        this.seLottieScanAnimation = lottieAnimationView;
        this.seScanImage = appCompatImageView2;
        this.startAdditionalInfo = appCompatTextView2;
        this.startDescription = appCompatTextView3;
        this.startStepOne = linearLayout3;
        this.startStepTwo = linearLayout4;
        this.startTitle = appCompatTextView4;
        this.stepOneIcon = imageView;
        this.stepOneText = textView;
        this.stepTwoIcon = imageView2;
        this.stepTwoText = textView2;
        this.stepsGroup = group;
    }

    public static ActivitySelfEncodeStartBinding bind(View view) {
        AppCompatImageView appCompatImageViewA;
        LottieAnimationView lottieAnimationViewA;
        AppCompatImageView appCompatImageViewA2;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        Group groupA;
        int i = R.id.error_inline;
        AppCompatTextView appCompatTextViewA4 = b.a(view, i);
        if (appCompatTextViewA4 != null && (appCompatImageViewA = b.a(view, (i = R.id.se_alert_image))) != null) {
            i = R.id.se_linear_eligible;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.se_linear_images;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (lottieAnimationViewA = b.a(view, (i = R.id.se_lottie_scan_animation))) != null && (appCompatImageViewA2 = b.a(view, (i = R.id.se_scan_image))) != null && (appCompatTextViewA = b.a(view, (i = R.id.start_additional_info))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.start_description))) != null) {
                    i = R.id.start_step_one;
                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                    if (linearLayout3 != null) {
                        i = R.id.start_step_two;
                        LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                        if (linearLayout4 != null && (appCompatTextViewA3 = b.a(view, (i = R.id.start_title))) != null) {
                            i = R.id.step_one_icon;
                            ImageView imageView = (ImageView) b.a(view, i);
                            if (imageView != null) {
                                i = R.id.step_one_text;
                                TextView textView = (TextView) b.a(view, i);
                                if (textView != null) {
                                    i = R.id.step_two_icon;
                                    ImageView imageView2 = (ImageView) b.a(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.step_two_text;
                                        TextView textView2 = (TextView) b.a(view, i);
                                        if (textView2 != null && (groupA = b.a(view, (i = R.id.steps_group))) != null) {
                                            return new ActivitySelfEncodeStartBinding((ConstraintLayout) view, appCompatTextViewA4, appCompatImageViewA, linearLayout, linearLayout2, lottieAnimationViewA, appCompatImageViewA2, appCompatTextViewA, appCompatTextViewA2, linearLayout3, linearLayout4, appCompatTextViewA3, imageView, textView, imageView2, textView2, groupA);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySelfEncodeStartBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySelfEncodeStartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_self_encode_start, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
