package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DiningPlanHistoryDateBinding implements a {
    public final ImageView myPlansStickyHeaderShadow;
    private final LinearLayout rootView;
    public final AppCompatTextView transactionDate;
    public final LinearLayout transactionSection;

    private DiningPlanHistoryDateBinding(LinearLayout linearLayout, ImageView imageView, AppCompatTextView appCompatTextView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.myPlansStickyHeaderShadow = imageView;
        this.transactionDate = appCompatTextView;
        this.transactionSection = linearLayout2;
    }

    public static DiningPlanHistoryDateBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.my_plans_sticky_header_shadow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null || (appCompatTextViewA = b.a(view, (i = R.id.transaction_date))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new DiningPlanHistoryDateBinding(linearLayout, imageView, appCompatTextViewA, linearLayout);
    }

    public static DiningPlanHistoryDateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiningPlanHistoryDateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dining_plan_history_date, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
