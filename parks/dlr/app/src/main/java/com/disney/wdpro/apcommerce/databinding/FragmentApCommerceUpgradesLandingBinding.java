package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentApCommerceUpgradesLandingBinding implements a {
    public final RecyclerView apUpgradesLandingRecyclerView;
    private final RelativeLayout rootView;

    private FragmentApCommerceUpgradesLandingBinding(RelativeLayout relativeLayout, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.apUpgradesLandingRecyclerView = recyclerView;
    }

    public static FragmentApCommerceUpgradesLandingBinding bind(View view) {
        int i = R.id.ap_upgrades_landing_recycler_view;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new FragmentApCommerceUpgradesLandingBinding((RelativeLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentApCommerceUpgradesLandingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApCommerceUpgradesLandingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_upgrades_landing, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
