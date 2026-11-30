package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivateMultipleMmEntitlementBinding implements a {
    public final FrameLayout activationMultipleMmEntitlementContainer;
    public final ConstraintLayout activationMultipleMmEntitlementContent;
    public final RecyclerView activationMultipleMmEntitlementRecycler;
    public final EntitlementActivationHeaderBinding entitlementActivationHeaderLayout;
    public final FrameLayout entitlementLoadingSpinner;
    public final VistaRadialLoader entitlementLoadingSpinnerIndicator;
    public final GlueTextView promptForMultipleEntitlementActivation;
    private final FrameLayout rootView;

    private ActivateMultipleMmEntitlementBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout, RecyclerView recyclerView, EntitlementActivationHeaderBinding entitlementActivationHeaderBinding, FrameLayout frameLayout3, VistaRadialLoader vistaRadialLoader, GlueTextView glueTextView) {
        this.rootView = frameLayout;
        this.activationMultipleMmEntitlementContainer = frameLayout2;
        this.activationMultipleMmEntitlementContent = constraintLayout;
        this.activationMultipleMmEntitlementRecycler = recyclerView;
        this.entitlementActivationHeaderLayout = entitlementActivationHeaderBinding;
        this.entitlementLoadingSpinner = frameLayout3;
        this.entitlementLoadingSpinnerIndicator = vistaRadialLoader;
        this.promptForMultipleEntitlementActivation = glueTextView;
    }

    public static ActivateMultipleMmEntitlementBinding bind(View view) {
        RecyclerView recyclerViewA;
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        GlueTextView glueTextViewA;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.activation_multiple_mm_entitlement_content;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null && (recyclerViewA = b.a(view, (i = R.id.activation_multiple_mm_entitlement_recycler))) != null && (viewA = b.a(view, (i = R.id.entitlement_activation_header_layout))) != null) {
            EntitlementActivationHeaderBinding entitlementActivationHeaderBindingBind = EntitlementActivationHeaderBinding.bind(viewA);
            i = R.id.entitlement_loading_spinner;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null && (vistaRadialLoaderA = b.a(view, (i = R.id.entitlement_loading_spinner_indicator))) != null && (glueTextViewA = b.a(view, (i = R.id.prompt_for_multiple_entitlement_activation))) != null) {
                return new ActivateMultipleMmEntitlementBinding(frameLayout, frameLayout, constraintLayoutA, recyclerViewA, entitlementActivationHeaderBindingBind, frameLayout2, vistaRadialLoaderA, glueTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivateMultipleMmEntitlementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivateMultipleMmEntitlementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activate_multiple_mm_entitlement, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
