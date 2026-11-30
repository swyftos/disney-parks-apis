package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineProductFragmentBinding implements a {
    public final ComposeView buttonAddToCart;
    public final OppDineProductFragmentLoadingViewBinding oppDineProductFragmentLoadingView;
    public final RecyclerView recyclerModifiers;
    private final ConstraintLayout rootView;

    private OppDineProductFragmentBinding(ConstraintLayout constraintLayout, ComposeView composeView, OppDineProductFragmentLoadingViewBinding oppDineProductFragmentLoadingViewBinding, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.buttonAddToCart = composeView;
        this.oppDineProductFragmentLoadingView = oppDineProductFragmentLoadingViewBinding;
        this.recyclerModifiers = recyclerView;
    }

    public static OppDineProductFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.button_add_to_cart;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null && (viewA = b.a(view, (i = R.id.opp_dine_product_fragment_loading_view))) != null) {
            OppDineProductFragmentLoadingViewBinding oppDineProductFragmentLoadingViewBindingBind = OppDineProductFragmentLoadingViewBinding.bind(viewA);
            int i2 = R.id.recycler_modifiers;
            RecyclerView recyclerViewA = b.a(view, i2);
            if (recyclerViewA != null) {
                return new OppDineProductFragmentBinding((ConstraintLayout) view, composeViewA, oppDineProductFragmentLoadingViewBindingBind, recyclerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineProductFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProductFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_product_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
