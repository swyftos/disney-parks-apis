package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSeatingAreaFragmentBinding implements a {
    public final Loader dineSeatingAreaProgressLoader;
    private final ConstraintLayout rootView;
    public final RecyclerView seatingAreaRecyclerView;

    private DineUiSeatingAreaFragmentBinding(ConstraintLayout constraintLayout, Loader loader, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.dineSeatingAreaProgressLoader = loader;
        this.seatingAreaRecyclerView = recyclerView;
    }

    public static DineUiSeatingAreaFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.dine_seating_area_progress_loader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (recyclerViewA = b.a(view, (i = R.id.seatingAreaRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineUiSeatingAreaFragmentBinding((ConstraintLayout) view, loaderA, recyclerViewA);
    }

    public static DineUiSeatingAreaFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSeatingAreaFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_seating_area_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
