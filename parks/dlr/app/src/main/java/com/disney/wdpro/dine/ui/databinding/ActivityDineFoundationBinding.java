package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ActivityDineFoundationBinding implements a {
    public final LinearLayout container;
    public final FrameLayout fragmentContainer;
    private final LinearLayout rootView;
    public final SnowballHeader snowballHeader;
    public final LinearLayout snowballHeaderContainer;
    public final FrameLayout tabContainer;

    private ActivityDineFoundationBinding(LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, SnowballHeader snowballHeader, LinearLayout linearLayout3, FrameLayout frameLayout2) {
        this.rootView = linearLayout;
        this.container = linearLayout2;
        this.fragmentContainer = frameLayout;
        this.snowballHeader = snowballHeader;
        this.snowballHeaderContainer = linearLayout3;
        this.tabContainer = frameLayout2;
    }

    public static ActivityDineFoundationBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (snowballHeaderA = b.a(view, (i = R.id.snowball_header))) != null) {
            i = R.id.snowball_header_container;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null) {
                i = R.id.tabContainer;
                FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                if (frameLayout2 != null) {
                    return new ActivityDineFoundationBinding(linearLayout, linearLayout, frameLayout, snowballHeaderA, linearLayout2, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityDineFoundationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDineFoundationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_dine_foundation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
