package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignActivityBinding implements a {
    public final View changeDesignOverlayBackground;
    public final MmdpChangeThemeBottomSheet designList;
    private final FrameLayout rootView;

    private MmdpChangeDesignActivityBinding(FrameLayout frameLayout, View view, MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet) {
        this.rootView = frameLayout;
        this.changeDesignOverlayBackground = view;
        this.designList = mmdpChangeThemeBottomSheet;
    }

    public static MmdpChangeDesignActivityBinding bind(View view) {
        int i = R.id.changeDesignOverlayBackground;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.designList;
            MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet = (MmdpChangeThemeBottomSheet) b.a(view, i);
            if (mmdpChangeThemeBottomSheet != null) {
                return new MmdpChangeDesignActivityBinding((FrameLayout) view, viewA, mmdpChangeThemeBottomSheet);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpChangeDesignActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpChangeDesignActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_change_design_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
