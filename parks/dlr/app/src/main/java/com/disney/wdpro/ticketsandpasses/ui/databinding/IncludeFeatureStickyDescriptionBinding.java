package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeFeatureStickyDescriptionBinding implements a {
    public final LinearLayout featureStickyDescriptionLayout;
    private final LinearLayout rootView;
    public final View txtFeatureStickyDescriptionBottomSeparator;

    private IncludeFeatureStickyDescriptionBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view) {
        this.rootView = linearLayout;
        this.featureStickyDescriptionLayout = linearLayout2;
        this.txtFeatureStickyDescriptionBottomSeparator = view;
    }

    public static IncludeFeatureStickyDescriptionBinding bind(View view) {
        View viewA;
        int i = R.id.feature_sticky_description_layout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout == null || (viewA = b.a(view, (i = R.id.txt_feature_sticky_description_bottom_separator))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new IncludeFeatureStickyDescriptionBinding((LinearLayout) view, linearLayout, viewA);
    }

    public static IncludeFeatureStickyDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeFeatureStickyDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_feature_sticky_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
