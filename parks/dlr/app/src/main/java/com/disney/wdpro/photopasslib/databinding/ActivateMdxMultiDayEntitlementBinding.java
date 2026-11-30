package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivateMdxMultiDayEntitlementBinding implements a {
    public final Button btnRedeem;
    public final EntitlementActivationHeaderBinding entitlementActivationHeaderLayout;
    public final FrameLayout loadingSpinner;
    public final VistaRadialLoader loadingSpinnerIndicator;
    public final RelativeLayout promptForActivation;
    private final FrameLayout rootView;

    private ActivateMdxMultiDayEntitlementBinding(FrameLayout frameLayout, Button button, EntitlementActivationHeaderBinding entitlementActivationHeaderBinding, FrameLayout frameLayout2, VistaRadialLoader vistaRadialLoader, RelativeLayout relativeLayout) {
        this.rootView = frameLayout;
        this.btnRedeem = button;
        this.entitlementActivationHeaderLayout = entitlementActivationHeaderBinding;
        this.loadingSpinner = frameLayout2;
        this.loadingSpinnerIndicator = vistaRadialLoader;
        this.promptForActivation = relativeLayout;
    }

    public static ActivateMdxMultiDayEntitlementBinding bind(View view) {
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.btn_redeem;
        Button button = (Button) b.a(view, i);
        if (button != null && (viewA = b.a(view, (i = R.id.entitlement_activation_header_layout))) != null) {
            EntitlementActivationHeaderBinding entitlementActivationHeaderBindingBind = EntitlementActivationHeaderBinding.bind(viewA);
            i = R.id.loading_spinner;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loading_spinner_indicator))) != null) {
                i = R.id.prompt_for_activation;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    return new ActivateMdxMultiDayEntitlementBinding((FrameLayout) view, button, entitlementActivationHeaderBindingBind, frameLayout, vistaRadialLoaderA, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivateMdxMultiDayEntitlementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivateMdxMultiDayEntitlementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activate_mdx_multi_day_entitlement, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
