package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqCommonLoadingBinding implements a {
    public final VistaRadialLoader loader;
    public final FrameLayout loaderContainer;
    private final FrameLayout rootView;

    private VqCommonLoadingBinding(FrameLayout frameLayout, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.loader = vistaRadialLoader;
        this.loaderContainer = frameLayout2;
    }

    public static VqCommonLoadingBinding bind(View view) {
        int i = R.id.loader;
        VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
        if (vistaRadialLoader == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new VqCommonLoadingBinding(frameLayout, vistaRadialLoader, frameLayout);
    }

    public static VqCommonLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCommonLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_common_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
