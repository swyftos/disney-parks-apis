package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class FeaturedCategoryRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final List<MenuFeaturedProductRecyclerModel> productList = new ArrayList();
    private final String title;

    public FeaturedCategoryRecyclerModel(String str) {
        this.title = str;
    }

    public void addProduct(MenuFeaturedProductRecyclerModel menuFeaturedProductRecyclerModel) {
        if (menuFeaturedProductRecyclerModel == null) {
            return;
        }
        this.productList.add(menuFeaturedProductRecyclerModel);
    }

    public List<MenuFeaturedProductRecyclerModel> getProductList() {
        return this.productList;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.MENU_FEATURED_CATEGORY_VIEW_TYPE;
    }

    public boolean hasProducts() {
        return !CollectionUtils.isNullOrEmpty(this.productList);
    }
}
