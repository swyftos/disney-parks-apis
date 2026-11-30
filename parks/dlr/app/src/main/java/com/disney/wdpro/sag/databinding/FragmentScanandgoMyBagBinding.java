package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.custom.FooterScanCheckoutView;
import com.disney.wdpro.sag.common.custom.FullScreenErrorView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FragmentScanandgoMyBagBinding implements a {
    public final FooterScanCheckoutView footerScanCheckoutView;
    public final LayoutScanngoMyBagEmptyBinding myBagEmptyBag;
    public final FullScreenErrorView myBagFullScreenErrorView;
    public final RecyclerView myBagViewsRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentScanandgoMyBagBinding(ConstraintLayout constraintLayout, FooterScanCheckoutView footerScanCheckoutView, LayoutScanngoMyBagEmptyBinding layoutScanngoMyBagEmptyBinding, FullScreenErrorView fullScreenErrorView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.footerScanCheckoutView = footerScanCheckoutView;
        this.myBagEmptyBag = layoutScanngoMyBagEmptyBinding;
        this.myBagFullScreenErrorView = fullScreenErrorView;
        this.myBagViewsRecyclerView = recyclerView;
    }

    public static FragmentScanandgoMyBagBinding bind(View view) {
        View viewA;
        RecyclerView recyclerViewA;
        int i = R.id.footerScanCheckoutView;
        FooterScanCheckoutView footerScanCheckoutView = (FooterScanCheckoutView) b.a(view, i);
        if (footerScanCheckoutView != null && (viewA = b.a(view, (i = R.id.myBagEmptyBag))) != null) {
            LayoutScanngoMyBagEmptyBinding layoutScanngoMyBagEmptyBindingBind = LayoutScanngoMyBagEmptyBinding.bind(viewA);
            i = R.id.myBagFullScreenErrorView;
            FullScreenErrorView fullScreenErrorView = (FullScreenErrorView) b.a(view, i);
            if (fullScreenErrorView != null && (recyclerViewA = b.a(view, (i = R.id.myBagViewsRecyclerView))) != null) {
                return new FragmentScanandgoMyBagBinding((ConstraintLayout) view, footerScanCheckoutView, layoutScanngoMyBagEmptyBindingBind, fullScreenErrorView, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentScanandgoMyBagBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScanandgoMyBagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scanandgo_my_bag, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
