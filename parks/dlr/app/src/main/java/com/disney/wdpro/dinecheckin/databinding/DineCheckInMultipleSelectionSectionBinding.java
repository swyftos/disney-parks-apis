package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInMultipleSelectionSectionBinding implements a {
    public final FrameLayout backgroundFrameLayout;
    public final TextView descriptionTextView;
    public final TextView iconTextView;
    private final ConstraintLayout rootView;

    private DineCheckInMultipleSelectionSectionBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.backgroundFrameLayout = frameLayout;
        this.descriptionTextView = textView;
        this.iconTextView = textView2;
    }

    public static DineCheckInMultipleSelectionSectionBinding bind(View view) {
        int i = R.id.backgroundFrameLayout;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.descriptionTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.iconTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new DineCheckInMultipleSelectionSectionBinding((ConstraintLayout) view, frameLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInMultipleSelectionSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInMultipleSelectionSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_multiple_selection_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
