package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaReviewSelectionExpandedPlansListCustomViewBinding implements a {
    public final MAReviewSelectionExpandedPlansListView clMaReviewExpandedPlansList;
    private final MAReviewSelectionExpandedPlansListView rootView;

    private MaReviewSelectionExpandedPlansListCustomViewBinding(MAReviewSelectionExpandedPlansListView mAReviewSelectionExpandedPlansListView, MAReviewSelectionExpandedPlansListView mAReviewSelectionExpandedPlansListView2) {
        this.rootView = mAReviewSelectionExpandedPlansListView;
        this.clMaReviewExpandedPlansList = mAReviewSelectionExpandedPlansListView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MaReviewSelectionExpandedPlansListCustomViewBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        MAReviewSelectionExpandedPlansListView mAReviewSelectionExpandedPlansListView = (MAReviewSelectionExpandedPlansListView) view;
        return new MaReviewSelectionExpandedPlansListCustomViewBinding(mAReviewSelectionExpandedPlansListView, mAReviewSelectionExpandedPlansListView);
    }

    public static MaReviewSelectionExpandedPlansListCustomViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionExpandedPlansListCustomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_expanded_plans_list_custom_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAReviewSelectionExpandedPlansListView getRoot() {
        return this.rootView;
    }
}
