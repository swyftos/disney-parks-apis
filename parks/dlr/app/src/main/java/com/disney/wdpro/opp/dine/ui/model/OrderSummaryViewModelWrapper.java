package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.review.adapter.BaseAmountChargedToCardDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseLabelAndPriceDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentDA;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OrderSummaryViewModelWrapper {
    private final DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModel;
    private final ItemCountRecyclerModel itemCountRecyclerModel;
    private final BaseLabelAndPriceDA.Model originalPriceModel;
    private final List<BaseLabelAndPriceDA.Model> promotions;
    private final com.disney.wdpro.fnb.commons.adapter.b promotionsDivider;
    private final List<BaseAmountChargedToCardDA.Model> storedValueCardModel;
    private final BaseLabelAndPriceDA.Model subtotalPriceModel;
    private List<com.disney.wdpro.fnb.commons.adapter.b> summaryDetails;
    private final BaseLabelAndPriceDA.Model taxPriceModel;
    private final TotalDiscountRecyclerModel totalDiscountRecyclerModel;
    private final BaseTotalPaymentDA.Model totalPaymentModel;

    public static class Builder {
        private ItemCountRecyclerModel itemCountRecyclerModel;
        private BaseLabelAndPriceDA.Model originalPriceModel;
        private DinePlanSummaryRecyclerModel paymentSummaryRecyclerModel;
        private List<BaseLabelAndPriceDA.Model> promotions;
        private com.disney.wdpro.fnb.commons.adapter.b promotionsDivider;
        private List<BaseAmountChargedToCardDA.Model> storedValueCardModel;
        private BaseLabelAndPriceDA.Model subtotalPriceModel;
        private BaseLabelAndPriceDA.Model taxPriceModel;
        private TotalDiscountRecyclerModel totalDiscountRecyclerModel;
        private BaseTotalPaymentDA.Model totalPaymentModel;

        public OrderSummaryViewModelWrapper build() {
            return new OrderSummaryViewModelWrapper(this);
        }

        public Builder setItemCountRecyclerModel(ItemCountRecyclerModel itemCountRecyclerModel) {
            this.itemCountRecyclerModel = itemCountRecyclerModel;
            return this;
        }

        public Builder setOriginalPriceRecyclerModel(BaseLabelAndPriceDA.Model model) {
            this.originalPriceModel = model;
            return this;
        }

        public Builder setPaymentSummaryRecyclerModel(DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModel) {
            this.paymentSummaryRecyclerModel = dinePlanSummaryRecyclerModel;
            return this;
        }

        public Builder setPromotions(List<BaseLabelAndPriceDA.Model> list) {
            this.promotions = list;
            return this;
        }

        public Builder setPromotionsDivider(com.disney.wdpro.fnb.commons.adapter.b bVar) {
            this.promotionsDivider = bVar;
            return this;
        }

        public Builder setStoredValueCardModel(List<BaseAmountChargedToCardDA.Model> list) {
            this.storedValueCardModel = list;
            return this;
        }

        public Builder setSubtotalPriceModel(BaseLabelAndPriceDA.Model model) {
            this.subtotalPriceModel = model;
            return this;
        }

        public Builder setTaxPriceModel(BaseLabelAndPriceDA.Model model) {
            this.taxPriceModel = model;
            return this;
        }

        public Builder setTotalDiscountRecyclerModel(TotalDiscountRecyclerModel totalDiscountRecyclerModel) {
            this.totalDiscountRecyclerModel = totalDiscountRecyclerModel;
            return this;
        }

        public Builder setTotalPaymentModel(BaseTotalPaymentDA.Model model) {
            this.totalPaymentModel = model;
            return this;
        }
    }

    private void buildSummaryDetails() {
        DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModel;
        ArrayList arrayListI = n1.i();
        this.summaryDetails = arrayListI;
        ItemCountRecyclerModel itemCountRecyclerModel = this.itemCountRecyclerModel;
        if (itemCountRecyclerModel != null) {
            arrayListI.add(itemCountRecyclerModel);
        }
        DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModel2 = this.dinePlanSummaryRecyclerModel;
        if (dinePlanSummaryRecyclerModel2 != null && dinePlanSummaryRecyclerModel2.hasDiningPlan()) {
            this.summaryDetails.add(this.dinePlanSummaryRecyclerModel);
        }
        com.disney.wdpro.fnb.commons.adapter.b bVar = this.originalPriceModel;
        if (bVar != null) {
            this.summaryDetails.add(bVar);
        }
        if (!com.disney.wdpro.commons.utils.d.a(this.promotions)) {
            this.summaryDetails.addAll(this.promotions);
            com.disney.wdpro.fnb.commons.adapter.b bVar2 = this.promotionsDivider;
            if (bVar2 != null) {
                this.summaryDetails.add(bVar2);
            }
        }
        TotalDiscountRecyclerModel totalDiscountRecyclerModel = this.totalDiscountRecyclerModel;
        if (totalDiscountRecyclerModel != null) {
            this.summaryDetails.add(totalDiscountRecyclerModel);
        }
        if (this.subtotalPriceModel != null && (dinePlanSummaryRecyclerModel = this.dinePlanSummaryRecyclerModel) != null && (dinePlanSummaryRecyclerModel.hasShowSubtotal() || this.dinePlanSummaryRecyclerModel.hasDiningPlan())) {
            this.summaryDetails.add(this.subtotalPriceModel);
        }
        com.disney.wdpro.fnb.commons.adapter.b bVar3 = this.taxPriceModel;
        if (bVar3 != null) {
            this.summaryDetails.add(bVar3);
        }
        List<BaseAmountChargedToCardDA.Model> list = this.storedValueCardModel;
        if (list != null) {
            this.summaryDetails.addAll(list);
        }
        com.disney.wdpro.fnb.commons.adapter.b bVar4 = this.totalPaymentModel;
        if (bVar4 != null) {
            this.summaryDetails.add(bVar4);
        }
    }

    public List<BaseAmountChargedToCardDA.Model> getStoredValueCardModel() {
        return this.storedValueCardModel;
    }

    public List<com.disney.wdpro.fnb.commons.adapter.b> getSummaryDetails() {
        return this.summaryDetails;
    }

    public BaseTotalPaymentDA.Model getTotalPaymentModel() {
        return this.totalPaymentModel;
    }

    private OrderSummaryViewModelWrapper(Builder builder) {
        this.dinePlanSummaryRecyclerModel = builder.paymentSummaryRecyclerModel;
        this.itemCountRecyclerModel = builder.itemCountRecyclerModel;
        this.originalPriceModel = builder.originalPriceModel;
        this.totalDiscountRecyclerModel = builder.totalDiscountRecyclerModel;
        this.totalPaymentModel = builder.totalPaymentModel;
        this.subtotalPriceModel = builder.subtotalPriceModel;
        this.taxPriceModel = builder.taxPriceModel;
        this.storedValueCardModel = builder.storedValueCardModel;
        this.promotions = builder.promotions;
        this.promotionsDivider = builder.promotionsDivider;
        buildSummaryDetails();
    }
}
