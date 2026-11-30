package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartEntryTitleRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ProductInCartTitleAccessibilityDA implements com.disney.wdpro.commons.adapter.a<ProductInCartTitleDA.ProductInCartTitleViewHolder, CartEntryTitleRecyclerModel> {
    public void onBindViewHolderAccessibility(ProductInCartTitleDA.ProductInCartTitleViewHolder productInCartTitleViewHolder, CartEntryTitleRecyclerModel cartEntryTitleRecyclerModel) {
        Context context = ((RecyclerView.g0) productInCartTitleViewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(cartEntryTitleRecyclerModel.getTitle());
        com.disney.wdpro.support.accessibility.d dVarAppendPriceDescriptionWithSeparator = AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVar, cartEntryTitleRecyclerModel.getPrice());
        dVarAppendPriceDescriptionWithSeparator.k(R.string.opp_dine_accessibility_header_suffix);
        productInCartTitleViewHolder.getContainer().setContentDescription(dVarAppendPriceDescriptionWithSeparator.toString());
    }
}
