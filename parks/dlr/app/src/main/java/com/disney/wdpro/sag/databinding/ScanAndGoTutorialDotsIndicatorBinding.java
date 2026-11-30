package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTutorialDotsIndicatorBinding implements a {
    private final ConstraintLayout rootView;
    public final ConstraintLayout sagDotsContainer;
    public final View sagFirstDot;
    public final View sagSecondDot;
    public final View sagThirdDot;

    private ScanAndGoTutorialDotsIndicatorBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, View view2, View view3) {
        this.rootView = constraintLayout;
        this.sagDotsContainer = constraintLayout2;
        this.sagFirstDot = view;
        this.sagSecondDot = view2;
        this.sagThirdDot = view3;
    }

    public static ScanAndGoTutorialDotsIndicatorBinding bind(View view) {
        View viewA;
        View viewA2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.sag_first_dot;
        View viewA3 = b.a(view, i);
        if (viewA3 == null || (viewA = b.a(view, (i = R.id.sag_second_dot))) == null || (viewA2 = b.a(view, (i = R.id.sag_third_dot))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ScanAndGoTutorialDotsIndicatorBinding(constraintLayout, constraintLayout, viewA3, viewA, viewA2);
    }

    public static ScanAndGoTutorialDotsIndicatorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScanAndGoTutorialDotsIndicatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_and_go_tutorial_dots_indicator, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
