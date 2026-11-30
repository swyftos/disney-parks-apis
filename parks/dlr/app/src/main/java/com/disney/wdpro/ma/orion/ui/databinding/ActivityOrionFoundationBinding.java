package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ActivityOrionFoundationBinding implements a {
    public final FrameLayout container;
    public final ActivityOrionHubBinding orionHubMotionLayout;
    private final CoordinatorLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final FrameLayout tabContainer;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityOrionFoundationBinding(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, ActivityOrionHubBinding activityOrionHubBinding, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout2, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.container = frameLayout;
        this.orionHubMotionLayout = activityOrionHubBinding;
        this.stackRoot = coordinatorLayout2;
        this.tabContainer = frameLayout2;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityOrionFoundationBinding bind(View view) {
        View viewA;
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (viewA = b.a(view, (i = R.id.orionHubMotionLayout))) != null) {
            ActivityOrionHubBinding activityOrionHubBindingBind = ActivityOrionHubBinding.bind(viewA);
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = R.id.tabContainer;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                return new ActivityOrionFoundationBinding(coordinatorLayout, frameLayout, activityOrionHubBindingBind, coordinatorLayout, frameLayout2, snowballHeaderA, appBarLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityOrionFoundationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityOrionFoundationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_orion_foundation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
