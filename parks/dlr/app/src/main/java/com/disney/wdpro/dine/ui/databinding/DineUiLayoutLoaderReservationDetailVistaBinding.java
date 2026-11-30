package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiLayoutLoaderReservationDetailVistaBinding implements a {
    public final VistaRadialLoader dineReservationDetailVistaRadialLoader;
    public final FrameLayout dineSimpleLoaderContainer;
    private final FrameLayout rootView;

    private DineUiLayoutLoaderReservationDetailVistaBinding(FrameLayout frameLayout, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.dineReservationDetailVistaRadialLoader = vistaRadialLoader;
        this.dineSimpleLoaderContainer = frameLayout2;
    }

    public static DineUiLayoutLoaderReservationDetailVistaBinding bind(View view) {
        int i = R.id.dine_reservation_detail_vista_radial_loader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new DineUiLayoutLoaderReservationDetailVistaBinding(frameLayout, vistaRadialLoaderA, frameLayout);
    }

    public static DineUiLayoutLoaderReservationDetailVistaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiLayoutLoaderReservationDetailVistaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_layout_loader_reservation_detail_vista, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
