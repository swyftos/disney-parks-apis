package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.DinePlanSummaryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.DinePlanCouponsView;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public abstract class BaseDinePlanSummaryDA implements com.disney.wdpro.commons.adapter.c<ReviewSummaryViewHolder, DinePlanSummaryRecyclerModel> {
    public static final int VIEW_TYPE = 2002;

    class ReviewSummaryViewHolder extends RecyclerView.g0 {
        private final DinePlanCouponsView dinePlanCouponsView;

        ReviewSummaryViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(BaseDinePlanSummaryDA.this.getLayoutId().intValue(), viewGroup, false));
            this.dinePlanCouponsView = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_review_summary_coupons);
        }

        public void bind(DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModel) {
            if (dinePlanSummaryRecyclerModel.hasDiningPlan()) {
                this.dinePlanCouponsView.setCoupons(dinePlanSummaryRecyclerModel.getSortedDinePlanCartFooterItems());
                this.dinePlanCouponsView.setVisibility(0);
            } else {
                this.dinePlanCouponsView.setVisibility(8);
            }
            String dinePlanSummaryTitle = dinePlanSummaryRecyclerModel.getDinePlanSummaryTitle();
            if (dinePlanSummaryTitle == null || dinePlanSummaryTitle.isEmpty()) {
                return;
            }
            this.dinePlanCouponsView.setCouponTitle(dinePlanSummaryTitle);
        }
    }

    abstract Integer getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ReviewSummaryViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ReviewSummaryViewHolder(viewGroup);
    }

    public void onBindViewHolder(ReviewSummaryViewHolder reviewSummaryViewHolder, DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModel) {
        reviewSummaryViewHolder.bind(dinePlanSummaryRecyclerModel);
    }
}
