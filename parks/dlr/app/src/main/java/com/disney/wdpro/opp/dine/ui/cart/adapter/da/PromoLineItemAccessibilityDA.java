package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.AccessibilityUtil;
import com.disney.wdpro.opp.dine.ui.model.PromoLineItemRecyclerModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class PromoLineItemAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BasePromoLineItemDA.PromoLineItemViewHolder, PromoLineItemRecyclerModel> {
    public void onBindViewHolderAccessibility(BasePromoLineItemDA.PromoLineItemViewHolder promoLineItemViewHolder, PromoLineItemRecyclerModel promoLineItemRecyclerModel) {
        Context context = ((RecyclerView.g0) promoLineItemViewHolder).itemView.getContext();
        Resources resources = context.getResources();
        int totalAppliedPromotionsAccessibility = promoLineItemRecyclerModel.getTotalAppliedPromotionsAccessibility();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.j(promoLineItemRecyclerModel.getPositionAccessibility() + 1, totalAppliedPromotionsAccessibility).f(resources.getQuantityString(R.plurals.opp_dine_accessibility_item_promo_and_discount, totalAppliedPromotionsAccessibility)).f(promoLineItemRecyclerModel.getDescription());
        if (promoLineItemViewHolder.getPromoValueTextView().getVisibility() == 0) {
            boolean zIsRefunded = promoLineItemRecyclerModel.isRefunded();
            int discountAmount = promoLineItemRecyclerModel.getDiscountAmount();
            if (zIsRefunded) {
                discountAmount = Math.abs(discountAmount);
            }
            AccessibilityUtil.appendPriceDescription(context, dVar, discountAmount);
        }
        dVar.m(resources.getString(R.string.opp_dine_accessibility_button_suffix));
        promoLineItemViewHolder.setViewAccessibility(dVar.p());
    }
}
