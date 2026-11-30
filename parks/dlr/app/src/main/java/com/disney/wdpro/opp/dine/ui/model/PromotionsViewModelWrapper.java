package com.disney.wdpro.opp.dine.ui.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class PromotionsViewModelWrapper {
    private final com.disney.wdpro.fnb.commons.adapter.b discountsFaqLinkRecyclerModel;
    private final PromoCodesRecyclerModel promoCodesRecyclerModel;
    private final List<PromotionItemRecyclerModel> promotionItemRecyclerModelList;
    private final com.disney.wdpro.fnb.commons.adapter.b promotionsLinkRecyclerModel;
    private final com.disney.wdpro.fnb.commons.adapter.b promotionsLoaderRecyclerModel;

    public static class Builder {
        private com.disney.wdpro.fnb.commons.adapter.b discountsFaqLinkRecyclerModel;
        private List<PromotionItemRecyclerModel> promotionItemRecyclerModelList = new ArrayList();
        private com.disney.wdpro.fnb.commons.adapter.b promotionsLinkRecyclerModel;
        private com.disney.wdpro.fnb.commons.adapter.b promotionsLoaderRecyclerModel;
        private PromoCodesRecyclerModel promotionsRecyclerModel;

        public PromotionsViewModelWrapper build() {
            return new PromotionsViewModelWrapper(this);
        }

        public Builder setDiscountsFaqLinkRecyclerModel(com.disney.wdpro.fnb.commons.adapter.b bVar) {
            this.discountsFaqLinkRecyclerModel = bVar;
            return this;
        }

        public Builder setPromotionItemRecyclerModelList(List<PromotionItemRecyclerModel> list) {
            this.promotionItemRecyclerModelList = list;
            return this;
        }

        public Builder setPromotionsLinkRecyclerModel(com.disney.wdpro.fnb.commons.adapter.b bVar) {
            this.promotionsLinkRecyclerModel = bVar;
            return this;
        }

        public Builder setPromotionsLoaderRecyclerModel(com.disney.wdpro.fnb.commons.adapter.b bVar) {
            this.promotionsLoaderRecyclerModel = bVar;
            return this;
        }

        public Builder setPromotionsRecyclerModel(PromoCodesRecyclerModel promoCodesRecyclerModel) {
            this.promotionsRecyclerModel = promoCodesRecyclerModel;
            return this;
        }
    }

    public com.disney.wdpro.fnb.commons.adapter.b getDiscountsFaqLinkRecyclerModel() {
        return this.discountsFaqLinkRecyclerModel;
    }

    public PromoCodesRecyclerModel getPromoCodesRecyclerModel() {
        return this.promoCodesRecyclerModel;
    }

    public List<PromotionItemRecyclerModel> getPromotionItemRecyclerModelList() {
        return this.promotionItemRecyclerModelList;
    }

    public com.disney.wdpro.fnb.commons.adapter.b getPromotionsLinkRecyclerModel() {
        return this.promotionsLinkRecyclerModel;
    }

    public com.disney.wdpro.fnb.commons.adapter.b getPromotionsLoaderRecyclerModel() {
        return this.promotionsLoaderRecyclerModel;
    }

    private PromotionsViewModelWrapper(Builder builder) {
        this.promoCodesRecyclerModel = builder.promotionsRecyclerModel;
        this.promotionsLoaderRecyclerModel = builder.promotionsLoaderRecyclerModel;
        this.promotionsLinkRecyclerModel = builder.promotionsLinkRecyclerModel;
        this.discountsFaqLinkRecyclerModel = builder.discountsFaqLinkRecyclerModel;
        this.promotionItemRecyclerModelList = builder.promotionItemRecyclerModelList;
    }
}
