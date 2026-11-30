package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.AccessibilityUtil;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterWithDinePlanRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.DinePlanCouponStringUtils;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartItemFooterDinePlanAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseCartItemFooterWithDinePlanDA.CartItemFooterWithDinePlanViewHolder, CartItemFooterWithDinePlanRecyclerModel> {
    public void onBindViewHolderAccessibility(BaseCartItemFooterWithDinePlanDA.CartItemFooterWithDinePlanViewHolder cartItemFooterWithDinePlanViewHolder, CartItemFooterWithDinePlanRecyclerModel cartItemFooterWithDinePlanRecyclerModel) {
        Context context = ((RecyclerView.g0) cartItemFooterWithDinePlanViewHolder).itemView.getContext();
        String itemString = DinePlanCouponStringUtils.getItemString(context.getResources(), cartItemFooterWithDinePlanRecyclerModel.getCartItemType(), cartItemFooterWithDinePlanRecyclerModel.getEntitlementCount());
        if (cartItemFooterWithDinePlanRecyclerModel.isRefunded()) {
            itemString = context.getString(R.string.opp_dine_cart_item_footer_negative_primary_text, itemString);
        }
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(context).k(R.string.opp_dine_accessibility_item_total_prefix).m(itemString);
        if (cartItemFooterWithDinePlanRecyclerModel.showModifiersExtraPrice()) {
            dVarM.k(R.string.opp_dine_accessibility_cart_item_footer_dine_plan_extra_modifier_price_prefix);
            dVarM = AccessibilityUtil.appendPriceDescription(context, dVarM, cartItemFooterWithDinePlanRecyclerModel.getModifiersExtraPrice());
        }
        if (cartItemFooterWithDinePlanRecyclerModel.hasToShowPerEntree()) {
            dVarM.k(R.string.opp_dine_cart_item_footer_included_with_meals_per_entree);
        }
        cartItemFooterWithDinePlanViewHolder.setContentDescription(dVarM.p());
    }
}
