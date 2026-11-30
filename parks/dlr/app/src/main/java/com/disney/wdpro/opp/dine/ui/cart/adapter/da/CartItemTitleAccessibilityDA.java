package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.AccessibilityUtil;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartItemTitleAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseCartItemTitleDA.ViewHolder, CartItemTitleRecyclerModel> {
    public void onBindViewHolderAccessibility(BaseCartItemTitleDA.ViewHolder viewHolder, CartItemTitleRecyclerModel cartItemTitleRecyclerModel) {
        String headerPosition;
        Context context = ((RecyclerView.g0) viewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        int positionAccessibility = cartItemTitleRecyclerModel.getPositionAccessibility();
        if (cartItemTitleRecyclerModel.isIncludedWithMealsAccessibility()) {
            headerPosition = viewHolder.getHeaderPositionIncludedWithMeals(positionAccessibility);
        } else {
            int totalItemsAccessibility = cartItemTitleRecyclerModel.getTotalItemsAccessibility();
            if (totalItemsAccessibility > 1 && positionAccessibility == 1) {
                dVar.f(viewHolder.getItemHeaderCardsCount(totalItemsAccessibility));
            }
            headerPosition = viewHolder.getHeaderPosition(positionAccessibility, totalItemsAccessibility);
        }
        dVar.m(headerPosition).m(cartItemTitleRecyclerModel.getTitle()).m(context.getString(R.string.opp_dine_accessibility_cart_item_header_base_price));
        viewHolder.setProductTitleContainerContentDescription(AccessibilityUtil.appendPriceDescription(context, dVar, cartItemTitleRecyclerModel.getPrice()).p());
    }
}
