package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiConflictResolutionFragmentBinding implements a {
    public final Loader conflictLoader;
    public final RecyclerView conflictRecyclerView;
    private final FrameLayout rootView;

    private DineUiConflictResolutionFragmentBinding(FrameLayout frameLayout, Loader loader, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.conflictLoader = loader;
        this.conflictRecyclerView = recyclerView;
    }

    public static DineUiConflictResolutionFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.conflictLoader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (recyclerViewA = b.a(view, (i = R.id.conflictRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineUiConflictResolutionFragmentBinding((FrameLayout) view, loaderA, recyclerViewA);
    }

    public static DineUiConflictResolutionFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiConflictResolutionFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_conflict_resolution_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
