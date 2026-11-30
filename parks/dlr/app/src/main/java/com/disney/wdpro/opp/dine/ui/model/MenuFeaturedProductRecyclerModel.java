package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class MenuFeaturedProductRecyclerModel extends MenuProductBaseRecyclerModel {

    public static class Builder extends MenuProductBaseRecyclerModel.Builder<Builder> {
        public MenuFeaturedProductRecyclerModel build() {
            return new MenuFeaturedProductRecyclerModel(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel.Builder
        public Builder getClassReference() {
            return this;
        }
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel
    public int getViewType() {
        return OPPAdapterConstants.MENU_FEATURED_ITEM_VIEW_TYPE;
    }

    private MenuFeaturedProductRecyclerModel(Builder builder) {
        super(builder);
    }
}
