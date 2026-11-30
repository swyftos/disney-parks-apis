package com.disney.wdpro.opp.dine.ui.model;

import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class PromotionsViewModel {
    private final List<PromotionRecyclerModel> promotionRecyclerModelList;

    public PromotionsViewModel(List<PromotionRecyclerModel> list) {
        this.promotionRecyclerModelList = list;
    }

    public List<PromotionRecyclerModel> getPromotionRecyclerModelList() {
        return this.promotionRecyclerModelList;
    }
}
