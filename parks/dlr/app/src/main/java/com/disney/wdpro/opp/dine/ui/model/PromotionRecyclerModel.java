package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class PromotionRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final String applyPromotionCta;
    private final String description;
    private final String offerDetailsLink;
    private final String promoCode;
    private final String promoCodeLabel;
    private final PromoDetails promoDetails;
    private final String title;

    public PromotionRecyclerModel(String str, String str2, String str3, PromoDetails promoDetails, String str4, String str5, String str6) {
        this.title = str;
        this.description = str2;
        this.promoCode = str3;
        this.promoDetails = promoDetails;
        this.offerDetailsLink = str4;
        this.applyPromotionCta = str5;
        this.promoCodeLabel = str6;
    }

    public String getApplyPromotionCta() {
        return this.applyPromotionCta;
    }

    public String getDescription() {
        return this.description;
    }

    public String getOfferDetailsLink() {
        return this.offerDetailsLink;
    }

    public String getPromoCode() {
        return this.promoCode;
    }

    public String getPromoCodeLabel() {
        return this.promoCodeLabel;
    }

    public PromoDetails getPromoDetails() {
        return this.promoDetails;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.PROMOTION_VIEW_TYPE;
    }
}
