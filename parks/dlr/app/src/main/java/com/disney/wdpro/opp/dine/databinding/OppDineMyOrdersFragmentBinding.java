package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMyOrdersFragmentBinding implements a {
    public final OppErrorView oppDineErrorMessageView;
    public final Loader oppLoader;
    public final RecyclerView oppRecyclerView;
    private final FrameLayout rootView;

    private OppDineMyOrdersFragmentBinding(FrameLayout frameLayout, OppErrorView oppErrorView, Loader loader, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.oppDineErrorMessageView = oppErrorView;
        this.oppLoader = loader;
        this.oppRecyclerView = recyclerView;
    }

    public static OppDineMyOrdersFragmentBinding bind(View view) {
        Loader loaderA;
        RecyclerView recyclerViewA;
        int i = R.id.opp_dine_error_message_view;
        OppErrorView oppErrorView = (OppErrorView) b.a(view, i);
        if (oppErrorView == null || (loaderA = b.a(view, (i = R.id.opp_loader))) == null || (recyclerViewA = b.a(view, (i = R.id.opp_recycler_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineMyOrdersFragmentBinding((FrameLayout) view, oppErrorView, loaderA, recyclerViewA);
    }

    public static OppDineMyOrdersFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMyOrdersFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_my_orders_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
