package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemVistaLoaderApCommerceBinding implements a {
    public final VistaRadialLoader apVistaRadialSpinner;
    public final View headerTopLine;
    private final LinearLayout rootView;

    private ItemVistaLoaderApCommerceBinding(LinearLayout linearLayout, VistaRadialLoader vistaRadialLoader, View view) {
        this.rootView = linearLayout;
        this.apVistaRadialSpinner = vistaRadialLoader;
        this.headerTopLine = view;
    }

    public static ItemVistaLoaderApCommerceBinding bind(View view) {
        View viewA;
        int i = R.id.ap_vista_radial_spinner;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA == null || (viewA = b.a(view, (i = R.id.header_top_line))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemVistaLoaderApCommerceBinding((LinearLayout) view, vistaRadialLoaderA, viewA);
    }

    public static ItemVistaLoaderApCommerceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemVistaLoaderApCommerceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_vista_loader_ap_commerce, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
