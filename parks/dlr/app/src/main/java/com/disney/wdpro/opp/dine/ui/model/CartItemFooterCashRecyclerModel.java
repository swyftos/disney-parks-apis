package com.disney.wdpro.opp.dine.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartItemFooterCashRecyclerModel extends CartItemFooterRecyclerModel {
    public static final int NO_DISCOUNT_VALUE = -1;
    private final int discountedPrice;
    private final boolean hasDiscount;
    private final int totalPrice;

    CartItemFooterCashRecyclerModel(String str, int i, boolean z, CartItemFooterCopyModel cartItemFooterCopyModel) {
        this(str, i, false, -1, z, cartItemFooterCopyModel);
    }

    public int getDiscountedPrice() {
        return this.discountedPrice;
    }

    public int getTotalPrice() {
        return this.totalPrice;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel
    public int getViewType() {
        return 2021;
    }

    public boolean hasDiscount() {
        return this.hasDiscount;
    }

    private CartItemFooterCashRecyclerModel(String str, int i, boolean z, int i2, boolean z2, CartItemFooterCopyModel cartItemFooterCopyModel) {
        super(str, z2, cartItemFooterCopyModel);
        this.totalPrice = i;
        this.hasDiscount = z;
        this.discountedPrice = i2;
    }

    CartItemFooterCashRecyclerModel(String str, int i, int i2, boolean z, CartItemFooterCopyModel cartItemFooterCopyModel) {
        this(str, i, true, i2, z, cartItemFooterCopyModel);
    }
}
