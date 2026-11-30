package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineDetailAccessibilityDetailsBinding implements a {
    public final LinearLayout dineDetailGuestAccessibilityFacets;
    public final TextView finderDetailGuestPoliciesAccessibilityHeader;
    private final LinearLayout rootView;

    private LayoutDineDetailAccessibilityDetailsBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.dineDetailGuestAccessibilityFacets = linearLayout2;
        this.finderDetailGuestPoliciesAccessibilityHeader = textView;
    }

    public static LayoutDineDetailAccessibilityDetailsBinding bind(View view) {
        int i = R.id.dine_detail_guest_accessibility_facets;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.finder_detail_guest_policies_accessibility_header;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new LayoutDineDetailAccessibilityDetailsBinding((LinearLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineDetailAccessibilityDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineDetailAccessibilityDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_detail_accessibility_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
