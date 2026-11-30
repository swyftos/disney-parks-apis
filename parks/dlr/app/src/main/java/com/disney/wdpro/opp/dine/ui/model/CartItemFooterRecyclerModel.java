package com.disney.wdpro.opp.dine.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class CartItemFooterRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final CartItemFooterCopyModel cartItemFooterCopyModel;
    private final boolean showDinePlanOptions;
    private final String uniqueId;

    CartItemFooterRecyclerModel(String str, boolean z, CartItemFooterCopyModel cartItemFooterCopyModel) {
        this.uniqueId = str;
        this.showDinePlanOptions = z;
        this.cartItemFooterCopyModel = cartItemFooterCopyModel;
    }

    public CartItemFooterCopyModel getCartItemFooterCopyModel() {
        return this.cartItemFooterCopyModel;
    }

    public String getId() {
        return this.uniqueId;
    }

    public abstract /* synthetic */ int getViewType();

    public boolean hasToShowDinePlanOptions() {
        return isEnabled() && this.showDinePlanOptions;
    }
}
