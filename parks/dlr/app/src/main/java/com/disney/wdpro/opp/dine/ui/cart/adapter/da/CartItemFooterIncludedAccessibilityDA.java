package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterIncludedWithMealsRecyclerModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartItemFooterIncludedAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseCartItemFooterIncludedDA.CartItemFooterIncludedViewHolder, CartItemFooterIncludedWithMealsRecyclerModel> {
    public void onBindViewHolderAccessibility(BaseCartItemFooterIncludedDA.CartItemFooterIncludedViewHolder cartItemFooterIncludedViewHolder, CartItemFooterIncludedWithMealsRecyclerModel cartItemFooterIncludedWithMealsRecyclerModel) {
        cartItemFooterIncludedViewHolder.setContentDescription(new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) cartItemFooterIncludedViewHolder).itemView.getContext()).k(R.string.opp_dine_accessibility_item_total_prefix).k(R.string.opp_dine_accessibility_included_with_meal).p());
    }
}
