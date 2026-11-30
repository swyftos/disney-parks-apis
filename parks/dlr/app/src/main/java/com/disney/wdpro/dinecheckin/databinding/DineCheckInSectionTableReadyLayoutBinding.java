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
public final class DineCheckInSectionTableReadyLayoutBinding implements a {
    public final TextView checkInHeading;
    public final TextView checkInSectionSubheading;
    private final ConstraintLayout rootView;

    private DineCheckInSectionTableReadyLayoutBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.checkInHeading = textView;
        this.checkInSectionSubheading = textView2;
    }

    public static DineCheckInSectionTableReadyLayoutBinding bind(View view) {
        int i = R.id.checkInHeading;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.checkInSectionSubheading;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineCheckInSectionTableReadyLayoutBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInSectionTableReadyLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInSectionTableReadyLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_section_table_ready_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
