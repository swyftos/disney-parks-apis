package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DineHistoryRedeemedContainerBinding implements a {
    public final AppCompatTextView entitlementBy;
    public final LinearLayout entitlementConsumedList;
    public final AppCompatTextView entitlementRestaurant;
    public final ConstraintLayout entitlementSection;
    public final Group entitlementSectionContent;
    public final AppCompatTextView entitlementTime;
    public final AppCompatTextView entitlementType;
    public final View itemDivider;
    private final ConstraintLayout rootView;

    private DineHistoryRedeemedContainerBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, LinearLayout linearLayout, AppCompatTextView appCompatTextView2, ConstraintLayout constraintLayout2, Group group, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, View view) {
        this.rootView = constraintLayout;
        this.entitlementBy = appCompatTextView;
        this.entitlementConsumedList = linearLayout;
        this.entitlementRestaurant = appCompatTextView2;
        this.entitlementSection = constraintLayout2;
        this.entitlementSectionContent = group;
        this.entitlementTime = appCompatTextView3;
        this.entitlementType = appCompatTextView4;
        this.itemDivider = view;
    }

    public static DineHistoryRedeemedContainerBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        View viewA;
        int i = R.id.entitlement_by;
        AppCompatTextView appCompatTextViewA4 = b.a(view, i);
        if (appCompatTextViewA4 != null) {
            i = R.id.entitlement_consumed_list;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (appCompatTextViewA = b.a(view, (i = R.id.entitlement_restaurant))) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.entitlement_section_content;
                Group groupA = b.a(view, i);
                if (groupA != null && (appCompatTextViewA2 = b.a(view, (i = R.id.entitlement_time))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.entitlement_type))) != null && (viewA = b.a(view, (i = R.id.item_divider))) != null) {
                    return new DineHistoryRedeemedContainerBinding(constraintLayout, appCompatTextViewA4, linearLayout, appCompatTextViewA, constraintLayout, groupA, appCompatTextViewA2, appCompatTextViewA3, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineHistoryRedeemedContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineHistoryRedeemedContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_history_redeemed_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
