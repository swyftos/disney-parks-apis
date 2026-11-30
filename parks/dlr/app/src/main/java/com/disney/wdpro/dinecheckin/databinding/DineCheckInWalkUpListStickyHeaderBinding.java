package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWalkUpListStickyHeaderBinding implements a {
    public final View headerBottomLine;
    public final TextView headerTexView;
    private final LinearLayout rootView;

    private DineCheckInWalkUpListStickyHeaderBinding(LinearLayout linearLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.headerBottomLine = view;
        this.headerTexView = textView;
    }

    public static DineCheckInWalkUpListStickyHeaderBinding bind(View view) {
        int i = R.id.header_bottom_line;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.headerTexView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new DineCheckInWalkUpListStickyHeaderBinding((LinearLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInWalkUpListStickyHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInWalkUpListStickyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_walk_up_list_sticky_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
