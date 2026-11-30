package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ActivityApCommerceBaseBinding implements a {
    public final AnimatedFloatingButton apsalesChatButton;
    public final FrameLayout container;
    public final LinearLayout loader;
    private final CoordinatorLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;
    public final VistaRadialLoader vistaRadialLoader;

    private ActivityApCommerceBaseBinding(CoordinatorLayout coordinatorLayout, AnimatedFloatingButton animatedFloatingButton, FrameLayout frameLayout, LinearLayout linearLayout, CoordinatorLayout coordinatorLayout2, SnowballHeader snowballHeader, AppBarLayout appBarLayout, VistaRadialLoader vistaRadialLoader) {
        this.rootView = coordinatorLayout;
        this.apsalesChatButton = animatedFloatingButton;
        this.container = frameLayout;
        this.loader = linearLayout;
        this.stackRoot = coordinatorLayout2;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
        this.vistaRadialLoader = vistaRadialLoader;
    }

    public static ActivityApCommerceBaseBinding bind(View view) {
        AppBarLayout appBarLayoutA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.apsales_chat_button;
        AnimatedFloatingButton animatedFloatingButtonA = b.a(view, i);
        if (animatedFloatingButtonA != null) {
            i = R.id.container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.loader;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                    i = R.id.toolbar;
                    SnowballHeader snowballHeaderA = b.a(view, i);
                    if (snowballHeaderA != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.vista_radial_loader))) != null) {
                        return new ActivityApCommerceBaseBinding(coordinatorLayout, animatedFloatingButtonA, frameLayout, linearLayout, coordinatorLayout, snowballHeaderA, appBarLayoutA, vistaRadialLoaderA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityApCommerceBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityApCommerceBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ap_commerce_base, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
