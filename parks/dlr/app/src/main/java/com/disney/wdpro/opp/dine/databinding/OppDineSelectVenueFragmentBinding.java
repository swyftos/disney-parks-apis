package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineSelectVenueFragmentBinding implements a {
    public final Loader oppLoader;
    public final RecyclerView oppVenuesRecyclerView;
    private final FrameLayout rootView;

    private OppDineSelectVenueFragmentBinding(FrameLayout frameLayout, Loader loader, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.oppLoader = loader;
        this.oppVenuesRecyclerView = recyclerView;
    }

    public static OppDineSelectVenueFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.opp_loader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (recyclerViewA = b.a(view, (i = R.id.opp_venues_recycler_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineSelectVenueFragmentBinding((FrameLayout) view, loaderA, recyclerViewA);
    }

    public static OppDineSelectVenueFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineSelectVenueFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_select_venue_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
