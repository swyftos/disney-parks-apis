package com.disney.wdpro.opp.dine.review.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewAndPurchaseTermsAndConditionsAccessibilityDA implements com.disney.wdpro.commons.adapter.a<ReviewAndPurchaseTermsAndConditionsDA.ReviewAndPurchaseFooterViewHolder, com.disney.wdpro.commons.adapter.g> {
    public void onBindViewHolderAccessibility(ReviewAndPurchaseTermsAndConditionsDA.ReviewAndPurchaseFooterViewHolder reviewAndPurchaseFooterViewHolder, com.disney.wdpro.commons.adapter.g gVar) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) reviewAndPurchaseFooterViewHolder).itemView.getContext());
        dVar.a(R.string.opp_dine_review_payment_purchase_info_text).k(R.string.opp_dine_accessibility_link_suffix);
        reviewAndPurchaseFooterViewHolder.setAccessibilityTermsAndConditions(dVar.p());
    }
}
