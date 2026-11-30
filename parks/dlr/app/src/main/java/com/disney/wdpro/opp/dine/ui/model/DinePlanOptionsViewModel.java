package com.disney.wdpro.opp.dine.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanOptionsViewModel {
    private final DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel;
    private final DinePlanOptionsDisclaimerRecyclerModel disclaimerRecyclerModel;
    private final String header;
    private final String loaderMessage;
    private final CartCardRecyclerModelWrapper productCard;
    private final String saveCta;

    public DinePlanOptionsViewModel(String str, String str2, String str3, DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel, CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper, DinePlanOptionsDisclaimerRecyclerModel dinePlanOptionsDisclaimerRecyclerModel) {
        this.dinePlanOptionsEntitlementRecyclerModel = dinePlanOptionsEntitlementRecyclerModel;
        this.productCard = cartCardRecyclerModelWrapper;
        this.disclaimerRecyclerModel = dinePlanOptionsDisclaimerRecyclerModel;
        this.header = str;
        this.saveCta = str2;
        this.loaderMessage = str3;
    }

    public CartItemFooterRecyclerModel getCartItemFooterRecyclerModel() {
        return this.productCard.getFooterRecyclerModel();
    }

    public DinePlanOptionsEntitlementRecyclerModel getDinePlanOptionsEntitlementRecyclerModel() {
        return this.dinePlanOptionsEntitlementRecyclerModel;
    }

    public DinePlanOptionsDisclaimerRecyclerModel getDisclaimerRecyclerModel() {
        return this.disclaimerRecyclerModel;
    }

    public String getHeader() {
        return this.header;
    }

    public String getLoaderMessage() {
        return this.loaderMessage;
    }

    public CartCardRecyclerModelWrapper getProductCard() {
        return this.productCard;
    }

    public String getSaveCta() {
        return this.saveCta;
    }

    public void setCartItemFooterRecyclerModel(CartItemFooterRecyclerModel cartItemFooterRecyclerModel) {
        getProductCard().updateFooterRecyclerModel(cartItemFooterRecyclerModel);
    }
}
