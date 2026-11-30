package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FragmentFullscreenLoaderBinding implements a {
    public final Loader disneyLoader;
    public final ConstraintLayout loaderContainer;
    private final ConstraintLayout rootView;

    private FragmentFullscreenLoaderBinding(ConstraintLayout constraintLayout, Loader loader, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.disneyLoader = loader;
        this.loaderContainer = constraintLayout2;
    }

    public static FragmentFullscreenLoaderBinding bind(View view) {
        int i = R.id.disneyLoader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new FragmentFullscreenLoaderBinding(constraintLayout, loaderA, constraintLayout);
    }

    public static FragmentFullscreenLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFullscreenLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_fullscreen_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
