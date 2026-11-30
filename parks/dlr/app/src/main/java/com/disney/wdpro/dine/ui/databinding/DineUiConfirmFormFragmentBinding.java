package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiConfirmFormFragmentBinding implements a {
    public final HyperionButton btnDineBookReservation;
    public final RecyclerView confirmFormRecyclerView;
    public final Loader progressLoader;
    private final ConstraintLayout rootView;

    private DineUiConfirmFormFragmentBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, RecyclerView recyclerView, Loader loader) {
        this.rootView = constraintLayout;
        this.btnDineBookReservation = hyperionButton;
        this.confirmFormRecyclerView = recyclerView;
        this.progressLoader = loader;
    }

    public static DineUiConfirmFormFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        Loader loaderA;
        int i = R.id.btn_dine_book_reservation;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA == null || (recyclerViewA = b.a(view, (i = R.id.confirm_form_recycler_view))) == null || (loaderA = b.a(view, (i = R.id.progress_loader))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineUiConfirmFormFragmentBinding((ConstraintLayout) view, hyperionButtonA, recyclerViewA, loaderA);
    }

    public static DineUiConfirmFormFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiConfirmFormFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_confirm_form_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
