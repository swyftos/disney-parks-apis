package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ItineraryHybridActivityBinding implements a {
    public final FrameLayout container;
    public final FrameLayout fragmentContainer;
    private final LinearLayout rootView;
    public final FrameLayout tabContainer;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;
    public final ItineraryHybridErrorBinding viewHybridError;
    public final Loader webviewLoader;

    private ItineraryHybridActivityBinding(LinearLayout linearLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, SnowballHeader snowballHeader, AppBarLayout appBarLayout, ItineraryHybridErrorBinding itineraryHybridErrorBinding, Loader loader) {
        this.rootView = linearLayout;
        this.container = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.tabContainer = frameLayout3;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
        this.viewHybridError = itineraryHybridErrorBinding;
        this.webviewLoader = loader;
    }

    public static ItineraryHybridActivityBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        View viewA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                i = R.id.tabContainer;
                FrameLayout frameLayout3 = (FrameLayout) b.a(view, i);
                if (frameLayout3 != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null && (viewA = b.a(view, (i = R.id.view_hybrid_error))) != null) {
                    ItineraryHybridErrorBinding itineraryHybridErrorBindingBind = ItineraryHybridErrorBinding.bind(viewA);
                    i = R.id.webview_loader;
                    Loader loaderA = b.a(view, i);
                    if (loaderA != null) {
                        return new ItineraryHybridActivityBinding((LinearLayout) view, frameLayout, frameLayout2, frameLayout3, snowballHeaderA, appBarLayoutA, itineraryHybridErrorBindingBind, loaderA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryHybridActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryHybridActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_hybrid_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
