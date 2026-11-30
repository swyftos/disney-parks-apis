package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentPamPurchasedPartyModalBinding implements a {
    public final OrionVistaLoaderOverlay loaderOverlay;
    public final RecyclerView pamPurchasedPartyRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentPamPurchasedPartyModalBinding(ConstraintLayout constraintLayout, OrionVistaLoaderOverlay orionVistaLoaderOverlay, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.loaderOverlay = orionVistaLoaderOverlay;
        this.pamPurchasedPartyRecyclerView = recyclerView;
    }

    public static FragmentPamPurchasedPartyModalBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.loaderOverlay;
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) b.a(view, i);
        if (orionVistaLoaderOverlay == null || (recyclerViewA = b.a(view, (i = R.id.pamPurchasedPartyRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentPamPurchasedPartyModalBinding((ConstraintLayout) view, orionVistaLoaderOverlay, recyclerViewA);
    }

    public static FragmentPamPurchasedPartyModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPamPurchasedPartyModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pam_purchased_party_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
