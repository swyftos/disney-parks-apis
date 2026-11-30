package com.disney.wdpro.opp.dine.ui.model;

import android.content.Context;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartItemFooterIncludedWithMealsRecyclerModel extends CartItemFooterRecyclerModel {
    private final int modifiersExtraPrice;
    private final boolean showModifiersExtraPrice;

    CartItemFooterIncludedWithMealsRecyclerModel(String str, boolean z, int i, CartItemFooterCopyModel cartItemFooterCopyModel) {
        super(str, false, cartItemFooterCopyModel);
        this.showModifiersExtraPrice = z;
        this.modifiersExtraPrice = i;
    }

    public String getLabel(Context context) {
        return context.getString(R.string.opp_dine_cart_item_footer_included_with_meals);
    }

    public int getModifiersExtraPrice() {
        return this.modifiersExtraPrice;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel
    public int getViewType() {
        return 2023;
    }

    public boolean showModifiersExtraPrice() {
        return this.showModifiersExtraPrice;
    }
}
