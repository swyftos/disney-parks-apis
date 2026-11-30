package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpActivityFoundationBinding implements a {
    public final FrameLayout fragmentContainer;
    private final LinearLayout rootView;
    public final FrameLayout tabContainer;
    public final SnowballHeader toolbar;
    public final AppBarLayout toolbarContainer;

    private MmdpActivityFoundationBinding(LinearLayout linearLayout, FrameLayout frameLayout, FrameLayout frameLayout2, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = linearLayout;
        this.fragmentContainer = frameLayout;
        this.tabContainer = frameLayout2;
        this.toolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static MmdpActivityFoundationBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.tabContainer;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null && (snowballHeaderA = b.a(view, (i = R.id.toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                return new MmdpActivityFoundationBinding((LinearLayout) view, frameLayout, frameLayout2, snowballHeaderA, appBarLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpActivityFoundationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpActivityFoundationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_activity_foundation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
