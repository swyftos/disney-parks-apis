package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiLayoutLoaderDaBinding implements a {
    public final FrameLayout dineSimpleLoaderContainer;
    private final FrameLayout rootView;

    private DineUiLayoutLoaderDaBinding(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.dineSimpleLoaderContainer = frameLayout2;
    }

    public static DineUiLayoutLoaderDaBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new DineUiLayoutLoaderDaBinding(frameLayout, frameLayout);
    }

    public static DineUiLayoutLoaderDaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiLayoutLoaderDaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_layout_loader_da, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
