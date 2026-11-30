package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ActivityOrionTipboardBinding implements a {
    public final FrameLayout container;
    private final LinearLayout rootView;
    public final CoordinatorLayout stackRoot;
    public final View statusBarScrim;
    public final FrameLayout tabContainer;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private ActivityOrionTipboardBinding(LinearLayout linearLayout, FrameLayout frameLayout, CoordinatorLayout coordinatorLayout, View view, FrameLayout frameLayout2, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = linearLayout;
        this.container = frameLayout;
        this.stackRoot = coordinatorLayout;
        this.statusBarScrim = view;
        this.tabContainer = frameLayout2;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivityOrionTipboardBinding bind(View view) {
        CoordinatorLayout coordinatorLayoutA;
        View viewA;
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (coordinatorLayoutA = b.a(view, (i = R.id.stackRoot))) != null && (viewA = b.a(view, (i = R.id.status_bar_scrim))) != null) {
            i = R.id.tabContainer;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                return new ActivityOrionTipboardBinding((LinearLayout) view, frameLayout, coordinatorLayoutA, viewA, frameLayout2, snowballHeaderA, appBarLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityOrionTipboardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityOrionTipboardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_orion_tipboard, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
