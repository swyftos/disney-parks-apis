package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartUpsellRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final MenuProduct product;
    private final String titleLabel;

    public CartUpsellRecyclerModel(MenuProduct menuProduct, String str) {
        this.product = menuProduct;
        this.titleLabel = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CartUpsellRecyclerModel cartUpsellRecyclerModel = (CartUpsellRecyclerModel) obj;
        return com.google.common.base.o.a(Boolean.valueOf(isEnabled()), Boolean.valueOf(cartUpsellRecyclerModel.isEnabled())) && com.google.common.base.o.a(this.product, cartUpsellRecyclerModel.product);
    }

    public String getImageUrl() {
        return this.product.getFeaturedImageUrl();
    }

    public int getPrice() {
        return this.product.getPrice();
    }

    public MenuProduct getProduct() {
        return this.product;
    }

    public String getTitle() {
        return this.product.getName();
    }

    public String getTitleLabel() {
        return this.titleLabel;
    }

    public int getViewType() {
        return OPPAdapterConstants.CART_UPSELL_ITEM;
    }

    public int hashCode() {
        return com.google.common.base.o.b(new Object[]{Boolean.valueOf(isEnabled()), this.product});
    }
}
