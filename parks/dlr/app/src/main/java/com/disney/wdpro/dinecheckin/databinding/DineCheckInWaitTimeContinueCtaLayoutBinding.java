package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWaitTimeContinueCtaLayoutBinding implements a {
    public final TextView noteLabel;
    public final TextView noteText;
    private final ConstraintLayout rootView;
    public final ConstraintLayout waitTimeContainer;
    public final Button waitTimeCta;
    public final LinearLayout waitTimeCtaViewGroup;

    private DineCheckInWaitTimeContinueCtaLayoutBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, Button button, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.noteLabel = textView;
        this.noteText = textView2;
        this.waitTimeContainer = constraintLayout2;
        this.waitTimeCta = button;
        this.waitTimeCtaViewGroup = linearLayout;
    }

    public static DineCheckInWaitTimeContinueCtaLayoutBinding bind(View view) {
        int i = R.id.noteLabel;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.noteText;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.waitTimeCta;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    i = R.id.waitTimeCtaViewGroup;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        return new DineCheckInWaitTimeContinueCtaLayoutBinding(constraintLayout, textView, textView2, constraintLayout, button, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInWaitTimeContinueCtaLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInWaitTimeContinueCtaLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_wait_time_continue_cta_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
