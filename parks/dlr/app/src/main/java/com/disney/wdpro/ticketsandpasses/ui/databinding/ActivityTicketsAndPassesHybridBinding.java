package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ActivityTicketsAndPassesHybridBinding implements a {
    public final FrameLayout container;
    public final FrameLayout fragmentContainer;
    public final RelativeLayout hybridLoaderContainer;
    private final CoordinatorLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityTicketsAndPassesHybridBinding(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, CoordinatorLayout coordinatorLayout2, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.container = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.hybridLoaderContainer = relativeLayout;
        this.stackRoot = coordinatorLayout2;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityTicketsAndPassesHybridBinding bind(View view) {
        AppBarLayout appBarLayoutA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                i = R.id.hybridLoaderContainer;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                    i = R.id.toolbar;
                    SnowballHeader snowballHeaderA = b.a(view, i);
                    if (snowballHeaderA != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                        return new ActivityTicketsAndPassesHybridBinding(coordinatorLayout, frameLayout, frameLayout2, relativeLayout, coordinatorLayout, snowballHeaderA, appBarLayoutA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTicketsAndPassesHybridBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTicketsAndPassesHybridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_tickets_and_passes_hybrid, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
