package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionSelectionConfirmedBinding implements a {
    public final HyperionButton btnViewMyDay;
    private final ConstraintLayout rootView;
    public final RecyclerView selectionConfirmedRecyclerView;

    private FragmentOrionSelectionConfirmedBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.btnViewMyDay = hyperionButton;
        this.selectionConfirmedRecyclerView = recyclerView;
    }

    public static FragmentOrionSelectionConfirmedBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.btnViewMyDay;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA == null || (recyclerViewA = b.a(view, (i = R.id.selectionConfirmedRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentOrionSelectionConfirmedBinding((ConstraintLayout) view, hyperionButtonA, recyclerViewA);
    }

    public static FragmentOrionSelectionConfirmedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionSelectionConfirmedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_selection_confirmed, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
