package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiWhiteLoaderLayoutBinding implements a {
    private final FrameLayout rootView;

    private DineUiWhiteLoaderLayoutBinding(FrameLayout frameLayout) {
        this.rootView = frameLayout;
    }

    public static DineUiWhiteLoaderLayoutBinding bind(View view) {
        if (view != null) {
            return new DineUiWhiteLoaderLayoutBinding((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiWhiteLoaderLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiWhiteLoaderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_white_loader_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
