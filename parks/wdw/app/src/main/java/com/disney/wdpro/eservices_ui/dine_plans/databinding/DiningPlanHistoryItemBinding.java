package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DiningPlanHistoryItemBinding implements a {
    public final AppCompatTextView entitlementAmount;
    public final AppCompatTextView entitlementIcon;
    public final ConstraintLayout entitlementItemContainer;
    public final AppCompatTextView entitlementName;
    private final ConstraintLayout rootView;

    private DiningPlanHistoryItemBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.entitlementAmount = appCompatTextView;
        this.entitlementIcon = appCompatTextView2;
        this.entitlementItemContainer = constraintLayout2;
        this.entitlementName = appCompatTextView3;
    }

    public static DiningPlanHistoryItemBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.entitlement_amount;
        AppCompatTextView appCompatTextViewA2 = b.a(view, i);
        if (appCompatTextViewA2 != null && (appCompatTextViewA = b.a(view, (i = R.id.entitlement_icon))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.entitlement_name;
            AppCompatTextView appCompatTextViewA3 = b.a(view, i);
            if (appCompatTextViewA3 != null) {
                return new DiningPlanHistoryItemBinding(constraintLayout, appCompatTextViewA2, appCompatTextViewA, constraintLayout, appCompatTextViewA3);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DiningPlanHistoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiningPlanHistoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dining_plan_history_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
