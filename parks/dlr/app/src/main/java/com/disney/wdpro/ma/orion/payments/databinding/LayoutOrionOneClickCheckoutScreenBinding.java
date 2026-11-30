package com.disney.wdpro.ma.orion.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class LayoutOrionOneClickCheckoutScreenBinding implements a {
    public final LayoutOrionOneClickCheckoutBinding checkoutLayout;
    public final VistaRadialLoader loaderLayout;
    private final FrameLayout rootView;

    private LayoutOrionOneClickCheckoutScreenBinding(FrameLayout frameLayout, LayoutOrionOneClickCheckoutBinding layoutOrionOneClickCheckoutBinding, VistaRadialLoader vistaRadialLoader) {
        this.rootView = frameLayout;
        this.checkoutLayout = layoutOrionOneClickCheckoutBinding;
        this.loaderLayout = vistaRadialLoader;
    }

    public static LayoutOrionOneClickCheckoutScreenBinding bind(View view) {
        int i = R.id.checkoutLayout;
        View viewA = b.a(view, i);
        if (viewA != null) {
            LayoutOrionOneClickCheckoutBinding layoutOrionOneClickCheckoutBindingBind = LayoutOrionOneClickCheckoutBinding.bind(viewA);
            int i2 = R.id.loaderLayout;
            VistaRadialLoader vistaRadialLoaderA = b.a(view, i2);
            if (vistaRadialLoaderA != null) {
                return new LayoutOrionOneClickCheckoutScreenBinding((FrameLayout) view, layoutOrionOneClickCheckoutBindingBind, vistaRadialLoaderA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutOrionOneClickCheckoutScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutOrionOneClickCheckoutScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_orion_one_click_checkout_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
