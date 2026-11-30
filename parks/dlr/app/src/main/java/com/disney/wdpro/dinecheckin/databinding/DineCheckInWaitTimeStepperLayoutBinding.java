package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWaitTimeStepperLayoutBinding implements a {
    public final TextSwitcher contentTextView;
    public final ConstraintLayout disclaimerViewGroup;
    public final TextView displayText;
    public final Button minusButton;
    public final ConstraintLayout partySizeViewGroup;
    public final Button plusButton;
    private final ConstraintLayout rootView;
    public final TextView subheadingText;
    public final TextView warningFarIcon;
    public final TextView warningText;

    private DineCheckInWaitTimeStepperLayoutBinding(ConstraintLayout constraintLayout, TextSwitcher textSwitcher, ConstraintLayout constraintLayout2, TextView textView, Button button, ConstraintLayout constraintLayout3, Button button2, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.contentTextView = textSwitcher;
        this.disclaimerViewGroup = constraintLayout2;
        this.displayText = textView;
        this.minusButton = button;
        this.partySizeViewGroup = constraintLayout3;
        this.plusButton = button2;
        this.subheadingText = textView2;
        this.warningFarIcon = textView3;
        this.warningText = textView4;
    }

    public static DineCheckInWaitTimeStepperLayoutBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        int i = R.id.content_text_view;
        TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
        if (textSwitcher != null && (constraintLayoutA = b.a(view, (i = R.id.disclaimer_view_group))) != null) {
            i = R.id.display_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.minus_button;
                Button button = (Button) b.a(view, i);
                if (button != null && (constraintLayoutA2 = b.a(view, (i = R.id.party_size_view_group))) != null) {
                    i = R.id.plus_button;
                    Button button2 = (Button) b.a(view, i);
                    if (button2 != null) {
                        i = R.id.subheading_text;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.warning_far_icon;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.warning_text;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    return new DineCheckInWaitTimeStepperLayoutBinding((ConstraintLayout) view, textSwitcher, constraintLayoutA, textView, button, constraintLayoutA2, button2, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInWaitTimeStepperLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInWaitTimeStepperLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_wait_time_stepper_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
