package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ActivityStaticBlockoutCalendarBinding implements a {
    public final FrameLayout container;
    private final CoordinatorLayout rootView;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityStaticBlockoutCalendarBinding(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.container = frameLayout;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityStaticBlockoutCalendarBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (snowballHeaderA = b.a(view, (i = R.id.toolbar))) == null || (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivityStaticBlockoutCalendarBinding((CoordinatorLayout) view, frameLayout, snowballHeaderA, appBarLayoutA);
    }

    public static ActivityStaticBlockoutCalendarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityStaticBlockoutCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_static_blockout_calendar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
