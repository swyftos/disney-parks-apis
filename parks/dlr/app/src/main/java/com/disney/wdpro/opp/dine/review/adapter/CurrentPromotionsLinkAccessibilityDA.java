package com.disney.wdpro.opp.dine.review.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class CurrentPromotionsLinkAccessibilityDA implements com.disney.wdpro.commons.adapter.a<CurrentPromotionsLinkDA.CurrentPromotionsLinkViewHolder, com.disney.wdpro.fnb.commons.adapter.b> {
    public void onBindViewHolderAccessibility(CurrentPromotionsLinkDA.CurrentPromotionsLinkViewHolder currentPromotionsLinkViewHolder, com.disney.wdpro.fnb.commons.adapter.b bVar) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) currentPromotionsLinkViewHolder).itemView.getContext());
        dVar.k(R.string.opp_dine_review_see_current_promotions_link_accessibility).k(R.string.accessibility_button_suffix);
        ((RecyclerView.g0) currentPromotionsLinkViewHolder).itemView.setContentDescription(dVar.p());
    }
}
