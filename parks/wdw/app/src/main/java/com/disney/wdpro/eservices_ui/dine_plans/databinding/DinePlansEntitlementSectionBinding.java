package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansEntitlementSectionBinding implements a {
    public final AppCompatTextView entitlementAvailable;
    public final GlueTextView entitlementAvailableLabel;
    public final AppCompatTextView entitlementIcon;
    public final AppCompatTextView entitlementIssued;
    public final AppCompatTextView entitlementRedeemed;
    public final ConstraintLayout entitlementSection;
    public final AppCompatTextView entitlementTitle;
    public final Guideline guideline;
    public final Guideline guideline2;
    private final ConstraintLayout rootView;
    public final View viewDivider;

    private DinePlansEntitlementSectionBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, GlueTextView glueTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView5, Guideline guideline, Guideline guideline2, View view) {
        this.rootView = constraintLayout;
        this.entitlementAvailable = appCompatTextView;
        this.entitlementAvailableLabel = glueTextView;
        this.entitlementIcon = appCompatTextView2;
        this.entitlementIssued = appCompatTextView3;
        this.entitlementRedeemed = appCompatTextView4;
        this.entitlementSection = constraintLayout2;
        this.entitlementTitle = appCompatTextView5;
        this.guideline = guideline;
        this.guideline2 = guideline2;
        this.viewDivider = view;
    }

    public static DinePlansEntitlementSectionBinding bind(View view) {
        GlueTextView glueTextViewA;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        Guideline guidelineA;
        Guideline guidelineA2;
        View viewA;
        int i = R.id.entitlement_available;
        AppCompatTextView appCompatTextViewA4 = b.a(view, i);
        if (appCompatTextViewA4 != null && (glueTextViewA = b.a(view, (i = R.id.entitlement_available_label))) != null && (appCompatTextViewA = b.a(view, (i = R.id.entitlement_icon))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.entitlement_issued))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.entitlement_redeemed))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.entitlement_title;
            AppCompatTextView appCompatTextViewA5 = b.a(view, i);
            if (appCompatTextViewA5 != null && (guidelineA = b.a(view, (i = R.id.guideline))) != null && (guidelineA2 = b.a(view, (i = R.id.guideline2))) != null && (viewA = b.a(view, (i = R.id.view_divider))) != null) {
                return new DinePlansEntitlementSectionBinding(constraintLayout, appCompatTextViewA4, glueTextViewA, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, constraintLayout, appCompatTextViewA5, guidelineA, guidelineA2, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DinePlansEntitlementSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DinePlansEntitlementSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_plans_entitlement_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
