package com.disney.wdpro.opp.dine.data.services.order.moo.model.promos;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class GuestPromotionsResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private List<GuestPromoDetails> promotions;

    public List<GuestPromoDetails> getPromotions() {
        return this.promotions;
    }
}
