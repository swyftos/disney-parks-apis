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
public final class FragmentOrionSelectionIntroBinding implements a {
    public final HyperionButton btnContinue;
    public final RecyclerView landingRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentOrionSelectionIntroBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.btnContinue = hyperionButton;
        this.landingRecyclerView = recyclerView;
    }

    public static FragmentOrionSelectionIntroBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.btnContinue;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA == null || (recyclerViewA = b.a(view, (i = R.id.landingRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentOrionSelectionIntroBinding((ConstraintLayout) view, hyperionButtonA, recyclerViewA);
    }

    public static FragmentOrionSelectionIntroBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionSelectionIntroBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_selection_intro, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
