package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ActivityTicketsAndPassesViewBinding implements a {
    public final FrameLayout container;
    public final CTASection ctaHeaderMenu;
    public final FrameLayout fragmentContainer;
    public final LinearLayout headerMenuContainer;
    public final LinearLayout mainContentContainerId;
    private final FrameLayout rootView;
    public final FrameLayout tabContainer;
    public final RelativeLayout ticketsAndPassesViewLoader;
    public final VistaRadialLoader ticketsAndPassesVistaLoader;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityTicketsAndPassesViewBinding(FrameLayout frameLayout, FrameLayout frameLayout2, CTASection cTASection, FrameLayout frameLayout3, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout4, RelativeLayout relativeLayout, VistaRadialLoader vistaRadialLoader, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = frameLayout;
        this.container = frameLayout2;
        this.ctaHeaderMenu = cTASection;
        this.fragmentContainer = frameLayout3;
        this.headerMenuContainer = linearLayout;
        this.mainContentContainerId = linearLayout2;
        this.tabContainer = frameLayout4;
        this.ticketsAndPassesViewLoader = relativeLayout;
        this.ticketsAndPassesVistaLoader = vistaRadialLoader;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityTicketsAndPassesViewBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.cta_header_menu;
        CTASection cTASectionA = b.a(view, i);
        if (cTASectionA != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                i = R.id.header_menu_container;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.main_content_container_id;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.tabContainer;
                        FrameLayout frameLayout3 = (FrameLayout) b.a(view, i);
                        if (frameLayout3 != null) {
                            i = R.id.tickets_and_passes_view_loader;
                            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                            if (relativeLayout != null && (vistaRadialLoaderA = b.a(view, (i = R.id.tickets_and_passes_vista_loader))) != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                                return new ActivityTicketsAndPassesViewBinding(frameLayout, frameLayout, cTASectionA, frameLayout2, linearLayout, linearLayout2, frameLayout3, relativeLayout, vistaRadialLoaderA, snowballHeaderA, appBarLayoutA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTicketsAndPassesViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTicketsAndPassesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_tickets_and_passes_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
