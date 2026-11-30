package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.common.AccessibilityUtil;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartModifierAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseCartModifierDA.ViewHolder, ReceiptModifierRecyclerModel> {
    public void onBindViewHolderAccessibility(BaseCartModifierDA.ViewHolder viewHolder, ReceiptModifierRecyclerModel receiptModifierRecyclerModel) {
        AccessibilityUtil.setAccessibilityForModifier(((RecyclerView.g0) viewHolder).itemView.getContext(), ((RecyclerView.g0) viewHolder).itemView, receiptModifierRecyclerModel);
    }
}
