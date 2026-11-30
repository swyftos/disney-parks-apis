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
public final class DineCheckInLineDividerDaLayoutBinding implements a {
    public final View leftView;
    public final View rightView;
    private final ConstraintLayout rootView;
    public final TextView waitTimeDividerIcon;

    private DineCheckInLineDividerDaLayoutBinding(ConstraintLayout constraintLayout, View view, View view2, TextView textView) {
        this.rootView = constraintLayout;
        this.leftView = view;
        this.rightView = view2;
        this.waitTimeDividerIcon = textView;
    }

    public static DineCheckInLineDividerDaLayoutBinding bind(View view) {
        View viewA;
        int i = R.id.leftView;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (viewA = b.a(view, (i = R.id.rightView))) != null) {
            i = R.id.waitTimeDividerIcon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new DineCheckInLineDividerDaLayoutBinding((ConstraintLayout) view, viewA2, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInLineDividerDaLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInLineDividerDaLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_line_divider_da_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
