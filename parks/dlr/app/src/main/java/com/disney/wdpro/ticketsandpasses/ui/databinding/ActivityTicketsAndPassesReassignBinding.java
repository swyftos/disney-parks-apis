package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ActivityTicketsAndPassesReassignBinding implements a {
    public final FrameLayout container;
    public final FrameLayout fragmentContainer;
    private final CoordinatorLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final VistaRadialLoader ticketsAndPassesVistaLoader;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityTicketsAndPassesReassignBinding(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, FrameLayout frameLayout2, CoordinatorLayout coordinatorLayout2, VistaRadialLoader vistaRadialLoader, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.container = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.stackRoot = coordinatorLayout2;
        this.ticketsAndPassesVistaLoader = vistaRadialLoader;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityTicketsAndPassesReassignBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                i = R.id.tickets_and_passes_vista_loader;
                VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
                if (vistaRadialLoaderA != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                    return new ActivityTicketsAndPassesReassignBinding(coordinatorLayout, frameLayout, frameLayout2, coordinatorLayout, vistaRadialLoaderA, snowballHeaderA, appBarLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTicketsAndPassesReassignBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTicketsAndPassesReassignBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_tickets_and_passes_reassign, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
