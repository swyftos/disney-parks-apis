package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DineHistoryLastUpdatedBinding implements a {
    public final AppCompatTextView diningPlanHistoryLastUpdated;
    private final LinearLayout rootView;
    public final LinearLayout transactionSection;

    private DineHistoryLastUpdatedBinding(LinearLayout linearLayout, AppCompatTextView appCompatTextView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.diningPlanHistoryLastUpdated = appCompatTextView;
        this.transactionSection = linearLayout2;
    }

    public static DineHistoryLastUpdatedBinding bind(View view) {
        int i = R.id.dining_plan_history_last_updated;
        AppCompatTextView appCompatTextViewA = b.a(view, i);
        if (appCompatTextViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new DineHistoryLastUpdatedBinding(linearLayout, appCompatTextViewA, linearLayout);
    }

    public static DineHistoryLastUpdatedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineHistoryLastUpdatedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_history_last_updated, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
