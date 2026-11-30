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
public final class FragmentOrionBookedExperienceModalBinding implements a {
    public final RecyclerView bookedExperienceModalRecyclerView;
    public final OrionVistaLoaderOverlay loaderOverlay;
    private final ConstraintLayout rootView;

    private FragmentOrionBookedExperienceModalBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, OrionVistaLoaderOverlay orionVistaLoaderOverlay) {
        this.rootView = constraintLayout;
        this.bookedExperienceModalRecyclerView = recyclerView;
        this.loaderOverlay = orionVistaLoaderOverlay;
    }

    public static FragmentOrionBookedExperienceModalBinding bind(View view) {
        int i = R.id.bookedExperienceModalRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.loaderOverlay;
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) b.a(view, i);
            if (orionVistaLoaderOverlay != null) {
                return new FragmentOrionBookedExperienceModalBinding((ConstraintLayout) view, recyclerViewA, orionVistaLoaderOverlay);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionBookedExperienceModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionBookedExperienceModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_booked_experience_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
