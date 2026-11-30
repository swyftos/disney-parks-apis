package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOfferDetailsFragmentBinding implements a {
    public final RecyclerView oppOfferDetailsRecyclerView;
    private final RecyclerView rootView;

    private OppDineOfferDetailsFragmentBinding(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.rootView = recyclerView;
        this.oppOfferDetailsRecyclerView = recyclerView2;
    }

    public static OppDineOfferDetailsFragmentBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new OppDineOfferDetailsFragmentBinding(recyclerView, recyclerView);
    }

    public static OppDineOfferDetailsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOfferDetailsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_offer_details_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RecyclerView getRoot() {
        return this.rootView;
    }
}
