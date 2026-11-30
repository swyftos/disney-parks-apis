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
public final class FragmentOrionReviewSelectionBinding implements a {
    public final HyperionButton btnContinue;
    public final OrionVistaLoaderOverlay loaderOverlay;
    public final RecyclerView reviewDetailsRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentOrionReviewSelectionBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, OrionVistaLoaderOverlay orionVistaLoaderOverlay, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.btnContinue = hyperionButton;
        this.loaderOverlay = orionVistaLoaderOverlay;
        this.reviewDetailsRecyclerView = recyclerView;
    }

    public static FragmentOrionReviewSelectionBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.btnContinue;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.loaderOverlay;
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) b.a(view, i);
            if (orionVistaLoaderOverlay != null && (recyclerViewA = b.a(view, (i = R.id.reviewDetailsRecyclerView))) != null) {
                return new FragmentOrionReviewSelectionBinding((ConstraintLayout) view, hyperionButtonA, orionVistaLoaderOverlay, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionReviewSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionReviewSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_review_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
