package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class WhiteLoaderLayoutBinding implements a {
    public final Loader dineWhiteLoader;
    private final FrameLayout rootView;

    private WhiteLoaderLayoutBinding(FrameLayout frameLayout, Loader loader) {
        this.rootView = frameLayout;
        this.dineWhiteLoader = loader;
    }

    public static WhiteLoaderLayoutBinding bind(View view) {
        int i = R.id.dine_white_loader;
        Loader loaderA = b.a(view, i);
        if (loaderA != null) {
            return new WhiteLoaderLayoutBinding((FrameLayout) view, loaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static WhiteLoaderLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WhiteLoaderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.white_loader_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
