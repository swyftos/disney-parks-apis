package com.disney.wdpro.ticketsandpasses.linking.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class ActivityTicketsAndPassesLinkPassBinding implements a {
    public final FrameLayout container;
    public final FrameLayout fragmentContainer;
    private final CoordinatorLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final FrameLayout ticketsAndPassesLinkContainer;
    public final VistaRadialLoader ticketsAndPassesLinkLoader;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityTicketsAndPassesLinkPassBinding(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, FrameLayout frameLayout2, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout3, VistaRadialLoader vistaRadialLoader, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.container = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.stackRoot = coordinatorLayout2;
        this.ticketsAndPassesLinkContainer = frameLayout3;
        this.ticketsAndPassesLinkLoader = vistaRadialLoader;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityTicketsAndPassesLinkPassBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                i = R.id.tickets_and_passes_link_container;
                FrameLayout frameLayout3 = (FrameLayout) b.a(view, i);
                if (frameLayout3 != null && (vistaRadialLoaderA = b.a(view, (i = R.id.tickets_and_passes_link_loader))) != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                    return new ActivityTicketsAndPassesLinkPassBinding(coordinatorLayout, frameLayout, frameLayout2, coordinatorLayout, frameLayout3, vistaRadialLoaderA, snowballHeaderA, appBarLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTicketsAndPassesLinkPassBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTicketsAndPassesLinkPassBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_tickets_and_passes_link_pass, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
