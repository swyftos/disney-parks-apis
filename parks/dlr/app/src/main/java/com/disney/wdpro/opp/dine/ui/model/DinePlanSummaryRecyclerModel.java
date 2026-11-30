package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import com.google.common.collect.n1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanSummaryRecyclerModel extends PaymentSummaryRecyclerModel {
    private final List<DinePlanCouponItem> dinePlanCouponItems;
    private final String dinePlanSummaryTitle;
    private final boolean isOrderPlaced;
    private final boolean showTopDividerView;

    public static final class Builder {
        private List<DinePlanCouponItem> dinePlanCouponItems = n1.i();
        private String dinePlanSummaryTitle;
        private boolean isOrderPlaced;
        private int itemsTotal;
        private int tax;
        private int totalDiscountAmount;
        private int totalPayment;

        public Builder addDinePlanCouponItem(DinePlanCouponItem dinePlanCouponItem) {
            this.dinePlanCouponItems.add(dinePlanCouponItem);
            return this;
        }

        public DinePlanSummaryRecyclerModel build() {
            return new DinePlanSummaryRecyclerModel(this);
        }

        public Builder setDinePlanCouponItem(List<DinePlanCouponItem> list) {
            this.dinePlanCouponItems = list;
            return this;
        }

        public Builder setDinePlanSummaryTitle(String str) {
            this.dinePlanSummaryTitle = str;
            return this;
        }

        public Builder setItemsTotal(int i) {
            this.itemsTotal = i;
            return this;
        }

        public Builder setOrderPlaced(boolean z) {
            this.isOrderPlaced = z;
            return this;
        }

        public Builder setTax(int i) {
            this.tax = i;
            return this;
        }

        public Builder setTotalDiscountAmount(int i) {
            this.totalDiscountAmount = i;
            return this;
        }

        public Builder setTotalPayment(int i) {
            this.totalPayment = i;
            return this;
        }
    }

    public String getDinePlanSummaryTitle() {
        return this.dinePlanSummaryTitle;
    }

    public List<DinePlanCouponItem> getSortedDinePlanCartFooterItems() {
        return this.dinePlanCouponItems;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.PaymentSummaryRecyclerModel
    public int getViewType() {
        return OPPAdapterConstants.REVIEW_PAYMENT_SUMMARY_VIEW_TYPE;
    }

    public boolean hasDiningPlan() {
        return !this.dinePlanCouponItems.isEmpty();
    }

    public boolean isOrderPlaced() {
        return this.isOrderPlaced;
    }

    public boolean isShowTopDividerView() {
        return this.showTopDividerView;
    }

    private DinePlanSummaryRecyclerModel(Builder builder) {
        super(builder.itemsTotal, builder.tax, builder.totalPayment, builder.totalDiscountAmount);
        List<DinePlanCouponItem> list = builder.dinePlanCouponItems;
        this.dinePlanCouponItems = list;
        Collections.sort(list);
        this.isOrderPlaced = builder.isOrderPlaced;
        this.showTopDividerView = Math.abs(builder.totalDiscountAmount) > 0;
        this.dinePlanSummaryTitle = builder.dinePlanSummaryTitle;
    }
}
