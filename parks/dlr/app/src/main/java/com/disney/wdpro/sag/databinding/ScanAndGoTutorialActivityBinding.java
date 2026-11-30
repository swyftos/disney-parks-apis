package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.tutorial.view.ScanAndGoTutorialDotIndicator;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTutorialActivityBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView sagTutorialCopyFake;
    public final TextView sagTutorialDismiss;
    public final ScanAndGoTutorialDotIndicator sagTutorialDotIndicator;
    public final Button sagTutorialNextStep;
    public final TextView sagTutorialStepFake;
    public final View sagTutorialStepImageFake;
    public final ViewPager2 sagTutorialViewPager;

    private ScanAndGoTutorialActivityBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ScanAndGoTutorialDotIndicator scanAndGoTutorialDotIndicator, Button button, TextView textView3, View view, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.sagTutorialCopyFake = textView;
        this.sagTutorialDismiss = textView2;
        this.sagTutorialDotIndicator = scanAndGoTutorialDotIndicator;
        this.sagTutorialNextStep = button;
        this.sagTutorialStepFake = textView3;
        this.sagTutorialStepImageFake = view;
        this.sagTutorialViewPager = viewPager2;
    }

    public static ScanAndGoTutorialActivityBinding bind(View view) {
        View viewA;
        ViewPager2 viewPager2A;
        int i = R.id.sag_tutorial_copy_fake;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.sag_tutorial_dismiss;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.sag_tutorial_dot_indicator;
                ScanAndGoTutorialDotIndicator scanAndGoTutorialDotIndicator = (ScanAndGoTutorialDotIndicator) b.a(view, i);
                if (scanAndGoTutorialDotIndicator != null) {
                    i = R.id.sag_tutorial_next_step;
                    Button button = (Button) b.a(view, i);
                    if (button != null) {
                        i = R.id.sag_tutorial_step_fake;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null && (viewA = b.a(view, (i = R.id.sag_tutorial_step_image_fake))) != null && (viewPager2A = b.a(view, (i = R.id.sag_tutorial_view_pager))) != null) {
                            return new ScanAndGoTutorialActivityBinding((ConstraintLayout) view, textView, textView2, scanAndGoTutorialDotIndicator, button, textView3, viewA, viewPager2A);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ScanAndGoTutorialActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScanAndGoTutorialActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_and_go_tutorial_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
