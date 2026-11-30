package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.review_selection.R$id;
import com.disney.wdpro.ma.support.review_selection.R$layout;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;

/* JADX INFO: loaded from: classes4.dex */
public final class MaReviewSelectionPlansExpandedListBinding implements ViewBinding {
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

    public static MaReviewSelectionPlansExpandedListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_review_selection_plans_expanded_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaReviewSelectionPlansExpandedListBinding bind(View view) {
        int i = R$id.cl_ma_review_selection_plans_header_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R$id.lv_ma_review_selection_plans_list;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R$id.plan_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R$id.plans_loader;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                    if (lottieAnimationView != null) {
                        i = R$id.tv_ma_review_selection_plans_header_icon;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R$id.tv_ma_review_selection_plans_header_text;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R$id.tv_no_plans_found;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R$id.warning_view;
                                    MAWarningView mAWarningView = (MAWarningView) ViewBindings.findChildViewById(view, i);
                                    if (mAWarningView != null) {
                                        return new MaReviewSelectionPlansExpandedListBinding((ConstraintLayout) view, constraintLayout, recyclerView, frameLayout, lottieAnimationView, textView, textView2, textView3, mAWarningView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
