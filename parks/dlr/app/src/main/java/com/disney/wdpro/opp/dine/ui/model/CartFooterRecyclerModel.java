package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartFooterRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final int cartSize;
    private final int subTotal;

    public CartFooterRecyclerModel(int i, int i2) {
        this.cartSize = i;
        this.subTotal = i2;
    }

    public int getCartSize() {
        return this.cartSize;
    }

    public int getSubTotal() {
        return this.subTotal;
    }

    public int getViewType() {
        return OPPAdapterConstants.CART_FOOTER_VIEW_TYPE;
    }
}
