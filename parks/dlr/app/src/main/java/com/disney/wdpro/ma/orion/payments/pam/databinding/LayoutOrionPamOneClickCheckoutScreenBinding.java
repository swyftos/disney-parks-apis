package com.disney.wdpro.ma.orion.payments.pam.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.orion.payments.pam.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class LayoutOrionPamOneClickCheckoutScreenBinding implements a {
    public final LayoutOrionPamOneClickCheckoutBinding checkoutLayout;
    public final VistaRadialLoader loaderLayout;
    private final FrameLayout rootView;

    private LayoutOrionPamOneClickCheckoutScreenBinding(FrameLayout frameLayout, LayoutOrionPamOneClickCheckoutBinding layoutOrionPamOneClickCheckoutBinding, VistaRadialLoader vistaRadialLoader) {
        this.rootView = frameLayout;
        this.checkoutLayout = layoutOrionPamOneClickCheckoutBinding;
        this.loaderLayout = vistaRadialLoader;
    }

    public static LayoutOrionPamOneClickCheckoutScreenBinding bind(View view) {
        int i = R.id.checkoutLayout;
        View viewA = b.a(view, i);
        if (viewA != null) {
            LayoutOrionPamOneClickCheckoutBinding layoutOrionPamOneClickCheckoutBindingBind = LayoutOrionPamOneClickCheckoutBinding.bind(viewA);
            int i2 = R.id.loaderLayout;
            VistaRadialLoader vistaRadialLoaderA = b.a(view, i2);
            if (vistaRadialLoaderA != null) {
                return new LayoutOrionPamOneClickCheckoutScreenBinding((FrameLayout) view, layoutOrionPamOneClickCheckoutBindingBind, vistaRadialLoaderA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutOrionPamOneClickCheckoutScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutOrionPamOneClickCheckoutScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_orion_pam_one_click_checkout_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
