package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaReviewSelectionPlansExpandedListBinding implements a {
    public final ConstraintLayout clMaReviewSelectionPlansHeaderContainer;
    public final RecyclerView lvMaReviewSelectionPlansList;
    public final FrameLayout planContainer;
    public final LottieAnimationView plansLoader;
    private final ConstraintLayout rootView;
    public final TextView tvMaReviewSelectionPlansHeaderIcon;
    public final TextView tvMaReviewSelectionPlansHeaderText;
    public final TextView tvNoPlansFound;
    public final MAWarningView warningView;

    private MaReviewSelectionPlansExpandedListBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, FrameLayout frameLayout, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3, MAWarningView mAWarningView) {
        this.rootView = constraintLayout;
        this.clMaReviewSelectionPlansHeaderContainer = constraintLayout2;
        this.lvMaReviewSelectionPlansList = recyclerView;
        this.planContainer = frameLayout;
        this.plansLoader = lottieAnimationView;
        this.tvMaReviewSelectionPlansHeaderIcon = textView;
        this.tvMaReviewSelectionPlansHeaderText = textView2;
        this.tvNoPlansFound = textView3;
        this.warningView = mAWarningView;
    }

    public static MaReviewSelectionPlansExpandedListBinding bind(View view) {
        RecyclerView recyclerViewA;
        LottieAnimationView lottieAnimationViewA;
        MAWarningView mAWarningViewA;
        int i = R.id.cl_ma_review_selection_plans_header_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null && (recyclerViewA = b.a(view, (i = R.id.lv_ma_review_selection_plans_list))) != null) {
            i = R.id.plan_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (lottieAnimationViewA = b.a(view, (i = R.id.plans_loader))) != null) {
                i = R.id.tv_ma_review_selection_plans_header_icon;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_ma_review_selection_plans_header_text;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_no_plans_found;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null && (mAWarningViewA = b.a(view, (i = R.id.warning_view))) != null) {
                            return new MaReviewSelectionPlansExpandedListBinding((ConstraintLayout) view, constraintLayoutA, recyclerViewA, frameLayout, lottieAnimationViewA, textView, textView2, textView3, mAWarningViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewSelectionPlansExpandedListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionPlansExpandedListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_plans_expanded_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
