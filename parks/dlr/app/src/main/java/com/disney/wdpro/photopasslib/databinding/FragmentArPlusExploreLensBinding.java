package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragmentArPlusExploreLensBinding implements a {
    public final ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensesGenieBanner;
    public final CoordinatorLayout arPlusExploreLensesGenieContainer;
    public final ArPlusHeaderBinding arPlusExploreLensesHeader;
    public final RecyclerView arPlusExploreLensesRecycler;
    private final ConstraintLayout rootView;

    private FragmentArPlusExploreLensBinding(ConstraintLayout constraintLayout, ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensGenieInfoItemBinding, CoordinatorLayout coordinatorLayout, ArPlusHeaderBinding arPlusHeaderBinding, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.arPlusExploreLensesGenieBanner = arPlusExploreLensGenieInfoItemBinding;
        this.arPlusExploreLensesGenieContainer = coordinatorLayout;
        this.arPlusExploreLensesHeader = arPlusHeaderBinding;
        this.arPlusExploreLensesRecycler = recyclerView;
    }

    public static FragmentArPlusExploreLensBinding bind(View view) {
        View viewA;
        int i = R.id.ar_plus_explore_lenses_genie_banner;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensGenieInfoItemBindingBind = ArPlusExploreLensGenieInfoItemBinding.bind(viewA2);
            i = R.id.ar_plus_explore_lenses_genie_container;
            CoordinatorLayout coordinatorLayoutA = b.a(view, i);
            if (coordinatorLayoutA != null && (viewA = b.a(view, (i = R.id.ar_plus_explore_lenses_header))) != null) {
                ArPlusHeaderBinding arPlusHeaderBindingBind = ArPlusHeaderBinding.bind(viewA);
                i = R.id.ar_plus_explore_lenses_recycler;
                RecyclerView recyclerViewA = b.a(view, i);
                if (recyclerViewA != null) {
                    return new FragmentArPlusExploreLensBinding((ConstraintLayout) view, arPlusExploreLensGenieInfoItemBindingBind, coordinatorLayoutA, arPlusHeaderBindingBind, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentArPlusExploreLensBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentArPlusExploreLensBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ar_plus_explore_lens, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
