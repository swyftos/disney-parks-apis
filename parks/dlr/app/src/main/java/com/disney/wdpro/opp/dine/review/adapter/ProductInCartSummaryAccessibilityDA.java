package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartEntrySummaryRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ProductInCartSummaryAccessibilityDA implements com.disney.wdpro.commons.adapter.a<ProductInCartSummaryDA.ProductInCartSummaryViewHolder, CartEntrySummaryRecyclerModel> {
    public void onBindViewHolderAccessibility(ProductInCartSummaryDA.ProductInCartSummaryViewHolder productInCartSummaryViewHolder, CartEntrySummaryRecyclerModel cartEntrySummaryRecyclerModel) {
        Context context = ((RecyclerView.g0) productInCartSummaryViewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(context.getString(R.string.opp_dine_review_cart_product_item_quantity_text, Integer.valueOf(cartEntrySummaryRecyclerModel.getQuantity()))).k(R.string.opp_dine_accessibility_subtotal);
        productInCartSummaryViewHolder.getContainer().setContentDescription(AccessibilityUtil.appendPriceDescription(context, dVar, cartEntrySummaryRecyclerModel.getTotalPrice()).toString());
    }
}
