package com.disney.wdpro.apcommerce.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PassholderAndProductItem {
    protected Guest guest;
    protected String productInstanceName;
    protected boolean showAvatar;
    protected String sku;

    public PassholderAndProductItem(Guest guest, String str, String str2, boolean z) {
        this.guest = guest;
        this.productInstanceName = str;
        this.sku = str2;
        this.showAvatar = z;
    }

    public Guest getGuest() {
        return this.guest;
    }

    public String getProductInstanceName() {
        return this.productInstanceName;
    }

    public String getSku() {
        return this.sku;
    }

    public boolean showAvatar() {
        return this.showAvatar;
    }
}
