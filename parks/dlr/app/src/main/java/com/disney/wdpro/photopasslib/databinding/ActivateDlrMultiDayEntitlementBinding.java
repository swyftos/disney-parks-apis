package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivateDlrMultiDayEntitlementBinding implements a {
    public final TextView activatingBody;
    public final TextView activatingBodyFooter;
    public final TextView activatingDescription;
    public final TextView activatingTitle;
    public final Button btnRedeem;
    public final EntitlementActivationHeaderBinding entitlementActivationHeaderLayout;
    public final FrameLayout loadingSpinner;
    public final VistaRadialLoader loadingSpinnerIndicator;
    public final TextView photoPassPlusDate;
    public final RelativeLayout promptForActivation;
    private final FrameLayout rootView;

    private ActivateDlrMultiDayEntitlementBinding(FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, Button button, EntitlementActivationHeaderBinding entitlementActivationHeaderBinding, FrameLayout frameLayout2, VistaRadialLoader vistaRadialLoader, TextView textView5, RelativeLayout relativeLayout) {
        this.rootView = frameLayout;
        this.activatingBody = textView;
        this.activatingBodyFooter = textView2;
        this.activatingDescription = textView3;
        this.activatingTitle = textView4;
        this.btnRedeem = button;
        this.entitlementActivationHeaderLayout = entitlementActivationHeaderBinding;
        this.loadingSpinner = frameLayout2;
        this.loadingSpinnerIndicator = vistaRadialLoader;
        this.photoPassPlusDate = textView5;
        this.promptForActivation = relativeLayout;
    }

    public static ActivateDlrMultiDayEntitlementBinding bind(View view) {
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.activatingBody;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.activatingBodyFooter;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.activatingDescription;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.activatingTitle;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.btn_redeem;
                        Button button = (Button) b.a(view, i);
                        if (button != null && (viewA = b.a(view, (i = R.id.entitlement_activation_header_layout))) != null) {
                            EntitlementActivationHeaderBinding entitlementActivationHeaderBindingBind = EntitlementActivationHeaderBinding.bind(viewA);
                            i = R.id.loading_spinner;
                            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                            if (frameLayout != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loading_spinner_indicator))) != null) {
                                i = R.id.photo_pass_plus_date;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    i = R.id.prompt_for_activation;
                                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                                    if (relativeLayout != null) {
                                        return new ActivateDlrMultiDayEntitlementBinding((FrameLayout) view, textView, textView2, textView3, textView4, button, entitlementActivationHeaderBindingBind, frameLayout, vistaRadialLoaderA, textView5, relativeLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivateDlrMultiDayEntitlementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivateDlrMultiDayEntitlementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activate_dlr_multi_day_entitlement, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
