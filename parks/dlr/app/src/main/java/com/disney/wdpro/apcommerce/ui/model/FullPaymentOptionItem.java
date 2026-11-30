package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class FullPaymentOptionItem implements PaymentOptionItem {
    private String price;

    public FullPaymentOptionItem(String str) {
        this.price = str;
    }

    public String getPrice() {
        return this.price;
    }

    @Override // com.disney.wdpro.apcommerce.ui.model.PaymentOptionItem
    public int getViewType() {
        return RecyclerViewConstants.FULL_PAYMENT_ITEM;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.model.PaymentOptionItem
    public boolean shouldDefaultEnableContinueButton() {
        return true;
    }
}
