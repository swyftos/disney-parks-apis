package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DineHistoryRefundedContainerBinding implements a {
    public final LinearLayout entitlementRefundedList;
    public final ConstraintLayout entitlementSection;
    public final Group entitlementSectionContent;
    public final AppCompatTextView entitlementTime;
    public final GlueTextView entitlementTitle;
    public final View itemDivider;
    private final ConstraintLayout rootView;

    private DineHistoryRefundedContainerBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, Group group, AppCompatTextView appCompatTextView, GlueTextView glueTextView, View view) {
        this.rootView = constraintLayout;
        this.entitlementRefundedList = linearLayout;
        this.entitlementSection = constraintLayout2;
        this.entitlementSectionContent = group;
        this.entitlementTime = appCompatTextView;
        this.entitlementTitle = glueTextView;
        this.itemDivider = view;
    }

    public static DineHistoryRefundedContainerBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        GlueTextView glueTextViewA;
        View viewA;
        int i = R.id.entitlement_refunded_list;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.entitlement_section_content;
            Group groupA = b.a(view, i);
            if (groupA != null && (appCompatTextViewA = b.a(view, (i = R.id.entitlement_time))) != null && (glueTextViewA = b.a(view, (i = R.id.entitlement_title))) != null && (viewA = b.a(view, (i = R.id.item_divider))) != null) {
                return new DineHistoryRefundedContainerBinding(constraintLayout, linearLayout, constraintLayout, groupA, appCompatTextViewA, glueTextViewA, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineHistoryRefundedContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineHistoryRefundedContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_history_refunded_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
