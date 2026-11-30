package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ActivityReservationDetailBinding implements a {
    public final VistaRadialLoader reservationDetailLoader;
    public final FrameLayout reservationDetailLoaderOverlay;
    public final ResortErrorScreenBinding resortErrorReservation;
    public final FrameLayout resortFragmentContainer;
    private final FrameLayout rootView;

    private ActivityReservationDetailBinding(FrameLayout frameLayout, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout2, ResortErrorScreenBinding resortErrorScreenBinding, FrameLayout frameLayout3) {
        this.rootView = frameLayout;
        this.reservationDetailLoader = vistaRadialLoader;
        this.reservationDetailLoaderOverlay = frameLayout2;
        this.resortErrorReservation = resortErrorScreenBinding;
        this.resortFragmentContainer = frameLayout3;
    }

    public static ActivityReservationDetailBinding bind(View view) {
        View viewA;
        int i = R.id.reservation_detail_loader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA != null) {
            i = R.id.reservation_detail_loader_overlay;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (viewA = b.a(view, (i = R.id.resort_error_reservation))) != null) {
                ResortErrorScreenBinding resortErrorScreenBindingBind = ResortErrorScreenBinding.bind(viewA);
                i = R.id.resort_fragment_container;
                FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                if (frameLayout2 != null) {
                    return new ActivityReservationDetailBinding((FrameLayout) view, vistaRadialLoaderA, frameLayout, resortErrorScreenBindingBind, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityReservationDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityReservationDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_reservation_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
