package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationDetailFragmentBinding implements a {
    public final VistaRadialLoader reservationDetailsLoader;
    public final RecyclerView reservationRecyclerView;
    private final ConstraintLayout rootView;

    private DineUiReservationDetailFragmentBinding(ConstraintLayout constraintLayout, VistaRadialLoader vistaRadialLoader, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.reservationDetailsLoader = vistaRadialLoader;
        this.reservationRecyclerView = recyclerView;
    }

    public static DineUiReservationDetailFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.reservationDetailsLoader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA == null || (recyclerViewA = b.a(view, (i = R.id.reservationRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineUiReservationDetailFragmentBinding((ConstraintLayout) view, vistaRadialLoaderA, recyclerViewA);
    }

    public static DineUiReservationDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_detail_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
