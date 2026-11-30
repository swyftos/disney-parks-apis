package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.review_selection.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaReviewSelectionPlanDuringThisTimeBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView tvPlansThisTime;

    private MaReviewSelectionPlanDuringThisTimeBinding(ConstraintLayout constraintLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.tvPlansThisTime = textView;
    }

    public static MaReviewSelectionPlanDuringThisTimeBinding bind(View view) {
        int i = R.id.tv_plans_this_time;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new MaReviewSelectionPlanDuringThisTimeBinding((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewSelectionPlanDuringThisTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionPlanDuringThisTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_plan_during_this_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
