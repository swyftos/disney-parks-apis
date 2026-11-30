package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivateMmEntitlementBinding implements a {
    public final LinearLayout activationBody;
    public final GlueTextView entitlementActivationCaption;
    public final GlueTextView entitlementActivationDisclaimer;
    public final EntitlementActivationHeaderBinding entitlementActivationHeaderLayout;
    public final View entitlementActivationLineBreak;
    public final GlueTextView entitlementActivationSubtitle;
    public final GlueTextView entitlementActivationTitle;
    public final Button entitlementBtnRedeem;
    public final FrameLayout entitlementCard;
    public final FrameLayout entitlementLoadingSpinner;
    public final VistaRadialLoader entitlementLoadingSpinnerIndicator;
    public final MmPurchaseNewViewBinding entitlementPurchaseNewContainer;
    public final RelativeLayout promptForEntitlementActivation;
    private final FrameLayout rootView;

    private ActivateMmEntitlementBinding(FrameLayout frameLayout, LinearLayout linearLayout, GlueTextView glueTextView, GlueTextView glueTextView2, EntitlementActivationHeaderBinding entitlementActivationHeaderBinding, View view, GlueTextView glueTextView3, GlueTextView glueTextView4, Button button, FrameLayout frameLayout2, FrameLayout frameLayout3, VistaRadialLoader vistaRadialLoader, MmPurchaseNewViewBinding mmPurchaseNewViewBinding, RelativeLayout relativeLayout) {
        this.rootView = frameLayout;
        this.activationBody = linearLayout;
        this.entitlementActivationCaption = glueTextView;
        this.entitlementActivationDisclaimer = glueTextView2;
        this.entitlementActivationHeaderLayout = entitlementActivationHeaderBinding;
        this.entitlementActivationLineBreak = view;
        this.entitlementActivationSubtitle = glueTextView3;
        this.entitlementActivationTitle = glueTextView4;
        this.entitlementBtnRedeem = button;
        this.entitlementCard = frameLayout2;
        this.entitlementLoadingSpinner = frameLayout3;
        this.entitlementLoadingSpinnerIndicator = vistaRadialLoader;
        this.entitlementPurchaseNewContainer = mmPurchaseNewViewBinding;
        this.promptForEntitlementActivation = relativeLayout;
    }

    public static ActivateMmEntitlementBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        View viewA;
        GlueTextView glueTextViewA3;
        GlueTextView glueTextViewA4;
        VistaRadialLoader vistaRadialLoaderA;
        View viewA2;
        int i = R.id.activation_body;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (glueTextViewA = b.a(view, (i = R.id.entitlement_activation_caption))) != null && (glueTextViewA2 = b.a(view, (i = R.id.entitlement_activation_disclaimer))) != null && (viewA = b.a(view, (i = R.id.entitlement_activation_header_layout))) != null) {
            EntitlementActivationHeaderBinding entitlementActivationHeaderBindingBind = EntitlementActivationHeaderBinding.bind(viewA);
            i = R.id.entitlement_activation_line_break;
            View viewA3 = b.a(view, i);
            if (viewA3 != null && (glueTextViewA3 = b.a(view, (i = R.id.entitlement_activation_subtitle))) != null && (glueTextViewA4 = b.a(view, (i = R.id.entitlement_activation_title))) != null) {
                i = R.id.entitlement_btn_redeem;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    i = R.id.entitlement_card;
                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                    if (frameLayout != null) {
                        i = R.id.entitlement_loading_spinner;
                        FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                        if (frameLayout2 != null && (vistaRadialLoaderA = b.a(view, (i = R.id.entitlement_loading_spinner_indicator))) != null && (viewA2 = b.a(view, (i = R.id.entitlement_purchase_new_container))) != null) {
                            MmPurchaseNewViewBinding mmPurchaseNewViewBindingBind = MmPurchaseNewViewBinding.bind(viewA2);
                            i = R.id.prompt_for_entitlement_activation;
                            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                            if (relativeLayout != null) {
                                return new ActivateMmEntitlementBinding((FrameLayout) view, linearLayout, glueTextViewA, glueTextViewA2, entitlementActivationHeaderBindingBind, viewA3, glueTextViewA3, glueTextViewA4, button, frameLayout, frameLayout2, vistaRadialLoaderA, mmPurchaseNewViewBindingBind, relativeLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivateMmEntitlementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivateMmEntitlementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activate_mm_entitlement, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
