package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.UpsellPrice;
import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class PriceGroup implements Serializable {
    private Pricing pricing;
    private p<UpsellPrice> upsellPricing = p.a();

    public Pricing getPricing() {
        return this.pricing;
    }

    public p<UpsellPrice> getUpsellPricing() {
        return this.upsellPricing;
    }
}
