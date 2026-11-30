package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FragmentScanandgoPastPurchasesBinding implements a {
    public final Loader loader;
    public final LayoutScanngoPastPurchasesEmptyBinding noPurchases;
    public final RecyclerView pastOrdersList;
    private final ConstraintLayout rootView;

    private FragmentScanandgoPastPurchasesBinding(ConstraintLayout constraintLayout, Loader loader, LayoutScanngoPastPurchasesEmptyBinding layoutScanngoPastPurchasesEmptyBinding, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.loader = loader;
        this.noPurchases = layoutScanngoPastPurchasesEmptyBinding;
        this.pastOrdersList = recyclerView;
    }

    public static FragmentScanandgoPastPurchasesBinding bind(View view) {
        View viewA;
        int i = R.id.loader;
        Loader loaderA = b.a(view, i);
        if (loaderA != null && (viewA = b.a(view, (i = R.id.noPurchases))) != null) {
            LayoutScanngoPastPurchasesEmptyBinding layoutScanngoPastPurchasesEmptyBindingBind = LayoutScanngoPastPurchasesEmptyBinding.bind(viewA);
            int i2 = R.id.pastOrdersList;
            RecyclerView recyclerViewA = b.a(view, i2);
            if (recyclerViewA != null) {
                return new FragmentScanandgoPastPurchasesBinding((ConstraintLayout) view, loaderA, layoutScanngoPastPurchasesEmptyBindingBind, recyclerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentScanandgoPastPurchasesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScanandgoPastPurchasesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scanandgo_past_purchases, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
