package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ActivityCarFinderBinding implements a {
    public final FrameLayout fragmentContainer;
    public final LinearLayout layoutContainer;
    private final CoordinatorLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final FrameLayout tabContainer;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityCarFinderBinding(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, LinearLayout linearLayout, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout2, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.fragmentContainer = frameLayout;
        this.layoutContainer = linearLayout;
        this.stackRoot = coordinatorLayout2;
        this.tabContainer = frameLayout2;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityCarFinderBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.layout_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                i = R.id.tabContainer;
                FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                if (frameLayout2 != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                    return new ActivityCarFinderBinding(coordinatorLayout, frameLayout, linearLayout, coordinatorLayout, frameLayout2, snowballHeaderA, appBarLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityCarFinderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCarFinderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_car_finder, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
