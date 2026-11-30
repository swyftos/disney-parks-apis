package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentReservationTransferScreenBinding implements a {
    public final Guideline paddedGuidelineEnd;
    public final Guideline paddedGuidelineStart;
    public final Guideline paddedGuidelineTop;
    public final Button reservationContainerContinueButton;
    public final TextView reservationDescription;
    private final ConstraintLayout rootView;

    private FragmentReservationTransferScreenBinding(ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, Guideline guideline3, Button button, TextView textView) {
        this.rootView = constraintLayout;
        this.paddedGuidelineEnd = guideline;
        this.paddedGuidelineStart = guideline2;
        this.paddedGuidelineTop = guideline3;
        this.reservationContainerContinueButton = button;
        this.reservationDescription = textView;
    }

    public static FragmentReservationTransferScreenBinding bind(View view) {
        Guideline guidelineA;
        Guideline guidelineA2;
        int i = R.id.padded_guideline_end;
        Guideline guidelineA3 = b.a(view, i);
        if (guidelineA3 != null && (guidelineA = b.a(view, (i = R.id.padded_guideline_start))) != null && (guidelineA2 = b.a(view, (i = R.id.padded_guideline_top))) != null) {
            i = R.id.reservation_container_continue_button;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.reservation_description;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new FragmentReservationTransferScreenBinding((ConstraintLayout) view, guidelineA3, guidelineA, guidelineA2, button, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentReservationTransferScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentReservationTransferScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_reservation_transfer_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
