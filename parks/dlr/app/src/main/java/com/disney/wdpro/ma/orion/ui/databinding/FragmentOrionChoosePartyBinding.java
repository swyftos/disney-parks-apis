package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionChoosePartyBinding implements a {
    public final OrionVistaLoaderOverlay loaderOverlay;
    public final HyperionButton maBtnChoosePartyContinue;
    public final ConstraintLayout maChoosePartyContainer;
    public final RecyclerView maRecyclerContainer;
    private final ConstraintLayout rootView;

    private FragmentOrionChoosePartyBinding(ConstraintLayout constraintLayout, OrionVistaLoaderOverlay orionVistaLoaderOverlay, HyperionButton hyperionButton, ConstraintLayout constraintLayout2, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.loaderOverlay = orionVistaLoaderOverlay;
        this.maBtnChoosePartyContinue = hyperionButton;
        this.maChoosePartyContainer = constraintLayout2;
        this.maRecyclerContainer = recyclerView;
    }

    public static FragmentOrionChoosePartyBinding bind(View view) {
        HyperionButton hyperionButtonA;
        int i = R.id.loaderOverlay;
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) b.a(view, i);
        if (orionVistaLoaderOverlay != null && (hyperionButtonA = b.a(view, (i = R.id.ma_btn_choose_party_continue))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.ma_recycler_container;
            RecyclerView recyclerViewA = b.a(view, i);
            if (recyclerViewA != null) {
                return new FragmentOrionChoosePartyBinding(constraintLayout, orionVistaLoaderOverlay, hyperionButtonA, constraintLayout, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionChoosePartyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionChoosePartyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_choose_party, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
