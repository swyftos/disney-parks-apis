package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemLoaderApRenewalsBinding implements a {
    public final View headerTopLine;
    public final Loader loaderFnfLanding;
    private final LinearLayout rootView;

    private ItemLoaderApRenewalsBinding(LinearLayout linearLayout, View view, Loader loader) {
        this.rootView = linearLayout;
        this.headerTopLine = view;
        this.loaderFnfLanding = loader;
    }

    public static ItemLoaderApRenewalsBinding bind(View view) {
        Loader loaderA;
        int i = R.id.header_top_line;
        View viewA = b.a(view, i);
        if (viewA == null || (loaderA = b.a(view, (i = R.id.loader_fnf_landing))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemLoaderApRenewalsBinding((LinearLayout) view, viewA, loaderA);
    }

    public static ItemLoaderApRenewalsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLoaderApRenewalsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_loader_ap_renewals, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
