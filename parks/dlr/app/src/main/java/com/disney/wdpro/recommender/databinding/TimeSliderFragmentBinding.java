package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class TimeSliderFragmentBinding implements a {
    public final AdjustableTimeSlider adjustableTimeSlider;
    public final TextView disclaimerIcon;
    public final LinearLayout disclaimerLayout;
    private final FrameLayout rootView;
    public final Group timeSliderAndDisclaimerGroup;
    public final TextView timeSliderComponentDetails;
    public final TextView timeSliderComponentDisclaimer;
    public final TextView timeSliderComponentTitle;
    public final CardView timeSliderContainer;
    public final ConstraintLayout timeSliderContainerLayout;
    public final FrameLayout timeSliderLayout;

    private TimeSliderFragmentBinding(FrameLayout frameLayout, AdjustableTimeSlider adjustableTimeSlider, TextView textView, LinearLayout linearLayout, Group group, TextView textView2, TextView textView3, TextView textView4, CardView cardView, ConstraintLayout constraintLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.adjustableTimeSlider = adjustableTimeSlider;
        this.disclaimerIcon = textView;
        this.disclaimerLayout = linearLayout;
        this.timeSliderAndDisclaimerGroup = group;
        this.timeSliderComponentDetails = textView2;
        this.timeSliderComponentDisclaimer = textView3;
        this.timeSliderComponentTitle = textView4;
        this.timeSliderContainer = cardView;
        this.timeSliderContainerLayout = constraintLayout;
        this.timeSliderLayout = frameLayout2;
    }

    public static TimeSliderFragmentBinding bind(View view) {
        Group groupA;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA;
        int i = R.id.adjustableTimeSlider;
        AdjustableTimeSlider adjustableTimeSliderA = b.a(view, i);
        if (adjustableTimeSliderA != null) {
            i = R.id.disclaimer_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.disclaimer_layout;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (groupA = b.a(view, (i = R.id.timeSliderAndDisclaimerGroup))) != null) {
                    i = R.id.timeSliderComponentDetails;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.timeSliderComponentDisclaimer;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.timeSliderComponentTitle;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null && (cardViewA = b.a(view, (i = R.id.timeSliderContainer))) != null && (constraintLayoutA = b.a(view, (i = R.id.timeSliderContainerLayout))) != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                return new TimeSliderFragmentBinding(frameLayout, adjustableTimeSliderA, textView, linearLayout, groupA, textView2, textView3, textView4, cardViewA, constraintLayoutA, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TimeSliderFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TimeSliderFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.time_slider_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
