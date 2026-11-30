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
public final class DineCheckInFragmentWalkUpListEmptyLayoutBinding implements a {
    public final TextView messageTextView;
    private final ConstraintLayout rootView;
    public final TextView textView;

    private DineCheckInFragmentWalkUpListEmptyLayoutBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.messageTextView = textView;
        this.textView = textView2;
    }

    public static DineCheckInFragmentWalkUpListEmptyLayoutBinding bind(View view) {
        int i = R.id.messageTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.textView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineCheckInFragmentWalkUpListEmptyLayoutBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInFragmentWalkUpListEmptyLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInFragmentWalkUpListEmptyLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_fragment_walk_up_list_empty_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
