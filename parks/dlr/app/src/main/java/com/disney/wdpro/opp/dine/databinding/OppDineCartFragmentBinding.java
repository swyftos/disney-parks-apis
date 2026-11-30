package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCartFragmentBinding implements a {
    public final ComposeView cartHalfStackDialog;
    public final Loader oppCartLoader;
    public final RecyclerView oppDineRecyclerCart;
    private final ConstraintLayout rootView;

    private OppDineCartFragmentBinding(ConstraintLayout constraintLayout, ComposeView composeView, Loader loader, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.cartHalfStackDialog = composeView;
        this.oppCartLoader = loader;
        this.oppDineRecyclerCart = recyclerView;
    }

    public static OppDineCartFragmentBinding bind(View view) {
        Loader loaderA;
        RecyclerView recyclerViewA;
        int i = R.id.cart_half_stack_dialog;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA == null || (loaderA = b.a(view, (i = R.id.opp_cart_loader))) == null || (recyclerViewA = b.a(view, (i = R.id.opp_dine_recycler_cart))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineCartFragmentBinding((ConstraintLayout) view, composeViewA, loaderA, recyclerViewA);
    }

    public static OppDineCartFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCartFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_cart_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
