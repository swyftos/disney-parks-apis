package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInEstimatedWaitTimeDaLayoutBinding implements a {
    public final TextView headingTextView;
    public final TextView minutesTextView;
    private final ConstraintLayout rootView;
    public final TextView waitTimeMaxAlertTexView;
    public final TextView waitTimeTextView;
    public final ConstraintLayout waitTimeViewGroup;

    private DineCheckInEstimatedWaitTimeDaLayoutBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.headingTextView = textView;
        this.minutesTextView = textView2;
        this.waitTimeMaxAlertTexView = textView3;
        this.waitTimeTextView = textView4;
        this.waitTimeViewGroup = constraintLayout2;
    }

    public static DineCheckInEstimatedWaitTimeDaLayoutBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.headingTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.minutesTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.waitTimeMaxAlertTexView;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.waitTimeTextView;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null && (constraintLayoutA = b.a(view, (i = R.id.waitTimeViewGroup))) != null) {
                        return new DineCheckInEstimatedWaitTimeDaLayoutBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, constraintLayoutA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInEstimatedWaitTimeDaLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInEstimatedWaitTimeDaLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_estimated_wait_time_da_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
