package com.disney.wdpro.opp.dine.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanCartItemFooterUtils {
    public static CartItemFooterCashRecyclerModel createCash(String str, int i, boolean z, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return new CartItemFooterCashRecyclerModel(str, i, z, cartItemFooterCopyModel);
    }

    public static CartItemFooterIncludedWithMealsRecyclerModel createForIncluded(String str, boolean z, int i, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return new CartItemFooterIncludedWithMealsRecyclerModel(str, z, i, cartItemFooterCopyModel);
    }

    public static CartItemFooterWithDinePlanRecyclerModel createWithDinePlan(String str, int i, int i2, boolean z, boolean z2, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return createWithDinePlan(str, i, i2, z, 0, z2, cartItemFooterCopyModel);
    }

    public static CartItemFooterCashRecyclerModel createCash(String str, int i, int i2, boolean z, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return new CartItemFooterCashRecyclerModel(str, i, i2, z, cartItemFooterCopyModel);
    }

    public static CartItemFooterWithDinePlanRecyclerModel createWithDinePlan(String str, int i, int i2, boolean z, int i3, boolean z2, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return createWithDinePlan(str, i, i2, z, i3 > 0, i3, false, z2, cartItemFooterCopyModel);
    }

    public static CartItemFooterWithDinePlanRecyclerModel createWithDinePlan(String str, int i, int i2, boolean z, boolean z2, int i3, boolean z3, boolean z4, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return new CartItemFooterWithDinePlanRecyclerModel.Builder().setEntitlementCount(i).setCartItemType(i2).setShowDinePlanOptions(z).setShowModifiersExtraPrice(z2).setModifiersExtraPrice(i3).setRefunded(z3).setShouldDisplayEntitlementCount(z4).setCartItemFooterCopyModel(cartItemFooterCopyModel).build(str);
    }
}
