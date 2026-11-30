package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.AccessibilityUtil;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterCashRecyclerModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartItemFooterCashAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseCartItemFooterCashDA.CartItemFooterCashViewHolder, CartItemFooterCashRecyclerModel> {
    public void onBindViewHolderAccessibility(BaseCartItemFooterCashDA.CartItemFooterCashViewHolder cartItemFooterCashViewHolder, CartItemFooterCashRecyclerModel cartItemFooterCashRecyclerModel) {
        Context context = ((RecyclerView.g0) cartItemFooterCashViewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVarK = new com.disney.wdpro.support.accessibility.d(context).k(R.string.opp_dine_accessibility_item_total_prefix);
        cartItemFooterCashViewHolder.setContentDescription((cartItemFooterCashRecyclerModel.hasDiscount() ? AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVarK, cartItemFooterCashRecyclerModel.getDiscountedPrice()) : AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVarK, cartItemFooterCashRecyclerModel.getTotalPrice())).p());
    }
}
