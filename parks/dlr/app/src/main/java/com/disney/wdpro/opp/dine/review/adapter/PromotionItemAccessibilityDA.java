package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class PromotionItemAccessibilityDA implements com.disney.wdpro.commons.adapter.a<PromotionItemDA.PromotionItemViewHolder, PromotionItemRecyclerModel> {
    private Context contextPromotion;

    private void setContainerPromotionAccessibility(PromotionItemDA.PromotionItemViewHolder promotionItemViewHolder, PromotionItemRecyclerModel promotionItemRecyclerModel) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.contextPromotion);
        dVar.m(promotionItemRecyclerModel.getTitle()).m(promotionItemRecyclerModel.getDescription());
        if (promotionItemRecyclerModel.displayPromoCode()) {
            dVar.m(promotionItemRecyclerModel.getPromoCode());
        }
        DisneyCheckBox disneyCheckBox = promotionItemViewHolder.getDisneyCheckBox();
        disneyCheckBox.setContentDescription(dVar.p());
        CharSequence contentDescription = disneyCheckBox.getContentDescription();
        if (!disneyCheckBox.f()) {
            contentDescription = new com.disney.wdpro.support.accessibility.d(this.contextPromotion).f(contentDescription.toString()).m(this.contextPromotion.getString(R.string.opp_dine_accesibility_promo_item_disabled)).p();
        }
        promotionItemViewHolder.setContainerAccessibility(contentDescription);
    }

    private void setPromotionLinkAccessibility(PromotionItemDA.PromotionItemViewHolder promotionItemViewHolder, PromotionItemRecyclerModel promotionItemRecyclerModel) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.contextPromotion);
        dVar.k(R.string.opp_dine_offer_details_link).k(R.string.accessibility_button_suffix);
        promotionItemViewHolder.setPromotionsDetailsLinkAccessibility(dVar.p());
    }

    public void onBindViewHolderAccessibility(PromotionItemDA.PromotionItemViewHolder promotionItemViewHolder, PromotionItemRecyclerModel promotionItemRecyclerModel) {
        this.contextPromotion = ((RecyclerView.g0) promotionItemViewHolder).itemView.getContext();
        setContainerPromotionAccessibility(promotionItemViewHolder, promotionItemRecyclerModel);
        setPromotionLinkAccessibility(promotionItemViewHolder, promotionItemRecyclerModel);
    }
}
