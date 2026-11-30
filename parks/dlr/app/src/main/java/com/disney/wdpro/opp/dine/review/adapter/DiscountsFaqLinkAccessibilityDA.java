package com.disney.wdpro.opp.dine.review.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class DiscountsFaqLinkAccessibilityDA implements com.disney.wdpro.commons.adapter.a<DiscountsFaqLinkDA.DiscountsFaqLinkViewHolder, DiscountsFaqLinkDA.Model> {
    public void onBindViewHolderAccessibility(DiscountsFaqLinkDA.DiscountsFaqLinkViewHolder discountsFaqLinkViewHolder, DiscountsFaqLinkDA.Model model) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) discountsFaqLinkViewHolder).itemView.getContext());
        dVar.m(model.getText()).k(R.string.opp_dine_accessibility_link_suffix);
        ((RecyclerView.g0) discountsFaqLinkViewHolder).itemView.setContentDescription(dVar.p());
    }
}
