package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentAffiliationBinding implements a {
    public final RecyclerView affiliationRecyclerView;
    public final Button buttonUpdateProductAndPrices;
    private final RelativeLayout rootView;

    private FragmentAffiliationBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, Button button) {
        this.rootView = relativeLayout;
        this.affiliationRecyclerView = recyclerView;
        this.buttonUpdateProductAndPrices = button;
    }

    public static FragmentAffiliationBinding bind(View view) {
        int i = R.id.affiliation_recycler_view;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.button_update_product_and_prices;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                return new FragmentAffiliationBinding((RelativeLayout) view, recyclerViewA, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAffiliationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAffiliationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_affiliation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
