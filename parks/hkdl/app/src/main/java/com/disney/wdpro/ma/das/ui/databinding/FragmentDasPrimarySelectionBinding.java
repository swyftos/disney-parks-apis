package com.disney.wdpro.ma.das.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class FragmentDasPrimarySelectionBinding implements a {
    public final HyperionButton dasButtonContinue;
    public final ConstraintLayout dasPartySelectionContainer;
    public final RecyclerView dasRecyclerContainer;
    private final ConstraintLayout rootView;

    private FragmentDasPrimarySelectionBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, ConstraintLayout constraintLayout2, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.dasButtonContinue = hyperionButton;
        this.dasPartySelectionContainer = constraintLayout2;
        this.dasRecyclerContainer = recyclerView;
    }

    public static FragmentDasPrimarySelectionBinding bind(View view) {
        int i = R.id.das_button_continue;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.das_recycler_container;
            RecyclerView recyclerViewA = b.a(view, i2);
            if (recyclerViewA != null) {
                return new FragmentDasPrimarySelectionBinding(constraintLayout, hyperionButtonA, constraintLayout, recyclerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDasPrimarySelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDasPrimarySelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_das_primary_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
