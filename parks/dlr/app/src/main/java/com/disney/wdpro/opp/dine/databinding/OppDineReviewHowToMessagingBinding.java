package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewHowToMessagingBinding implements a {
    public final View bottomGraySeparator;
    public final LinearLayout oppDineHowToContainer;
    private final LinearLayout rootView;

    private OppDineReviewHowToMessagingBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.bottomGraySeparator = view;
        this.oppDineHowToContainer = linearLayout2;
    }

    public static OppDineReviewHowToMessagingBinding bind(View view) {
        int i = R.id.bottom_gray_separator;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.opp_dine_how_to_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                return new OppDineReviewHowToMessagingBinding((LinearLayout) view, viewA, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewHowToMessagingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewHowToMessagingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_how_to_messaging, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
