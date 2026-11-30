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
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivateOneDayEntitlementBinding implements a {
    public final GlueTextView activatingBody;
    public final GlueTextView activatingBodyFooter;
    public final GlueTextView activatingDescription;
    public final GlueTextView activatingTitle;
    public final Button btnRedeem;
    public final EntitlementActivationHeaderBinding entitlementActivationHeaderLayout;
    public final FrameLayout loadingSpinner;
    public final VistaRadialLoader loadingSpinnerIndicator;
    public final TextView photoPassPlusDate;
    public final RelativeLayout promptForActivation;
    private final FrameLayout rootView;

    private ActivateOneDayEntitlementBinding(FrameLayout frameLayout, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3, GlueTextView glueTextView4, Button button, EntitlementActivationHeaderBinding entitlementActivationHeaderBinding, FrameLayout frameLayout2, VistaRadialLoader vistaRadialLoader, TextView textView, RelativeLayout relativeLayout) {
        this.rootView = frameLayout;
        this.activatingBody = glueTextView;
        this.activatingBodyFooter = glueTextView2;
        this.activatingDescription = glueTextView3;
        this.activatingTitle = glueTextView4;
        this.btnRedeem = button;
        this.entitlementActivationHeaderLayout = entitlementActivationHeaderBinding;
        this.loadingSpinner = frameLayout2;
        this.loadingSpinnerIndicator = vistaRadialLoader;
        this.photoPassPlusDate = textView;
        this.promptForActivation = relativeLayout;
    }

    public static ActivateOneDayEntitlementBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        GlueTextView glueTextViewA3;
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.activatingBody;
        GlueTextView glueTextViewA4 = b.a(view, i);
        if (glueTextViewA4 != null && (glueTextViewA = b.a(view, (i = R.id.activatingBodyFooter))) != null && (glueTextViewA2 = b.a(view, (i = R.id.activatingDescription))) != null && (glueTextViewA3 = b.a(view, (i = R.id.activatingTitle))) != null) {
            i = R.id.btn_redeem;
            Button button = (Button) b.a(view, i);
            if (button != null && (viewA = b.a(view, (i = R.id.entitlement_activation_header_layout))) != null) {
                EntitlementActivationHeaderBinding entitlementActivationHeaderBindingBind = EntitlementActivationHeaderBinding.bind(viewA);
                i = R.id.loading_spinner;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loading_spinner_indicator))) != null) {
                    i = R.id.photo_pass_plus_date;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.prompt_for_activation;
                        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                        if (relativeLayout != null) {
                            return new ActivateOneDayEntitlementBinding((FrameLayout) view, glueTextViewA4, glueTextViewA, glueTextViewA2, glueTextViewA3, button, entitlementActivationHeaderBindingBind, frameLayout, vistaRadialLoaderA, textView, relativeLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivateOneDayEntitlementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivateOneDayEntitlementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activate_one_day_entitlement, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
