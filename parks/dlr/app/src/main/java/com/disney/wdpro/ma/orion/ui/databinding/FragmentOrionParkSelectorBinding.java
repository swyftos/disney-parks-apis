package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionParkSelectorBinding implements a {
    public final View divider;
    public final TextView parkTitleTextView;
    public final ConstraintLayout parkTitleTextViewContainer;
    public final LinearLayout parksContainerLinearLayout;
    private final ConstraintLayout rootView;

    private FragmentOrionParkSelectorBinding(ConstraintLayout constraintLayout, View view, TextView textView, ConstraintLayout constraintLayout2, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.parkTitleTextView = textView;
        this.parkTitleTextViewContainer = constraintLayout2;
        this.parksContainerLinearLayout = linearLayout;
    }

    public static FragmentOrionParkSelectorBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.parkTitleTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (constraintLayoutA = b.a(view, (i = R.id.parkTitleTextViewContainer))) != null) {
                i = R.id.parksContainerLinearLayout;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    return new FragmentOrionParkSelectorBinding((ConstraintLayout) view, viewA, textView, constraintLayoutA, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionParkSelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionParkSelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_park_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
