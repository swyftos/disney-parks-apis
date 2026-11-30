package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductKey implements Serializable {
    private p<String> addOn = p.a();
    private String discountGroup;
    private String productType;

    public p<String> getAddOn() {
        p<String> pVar = this.addOn;
        return pVar == null ? p.a() : pVar;
    }

    public String getDiscountGroup() {
        return this.discountGroup;
    }

    public String getProductType() {
        return this.productType;
    }
}
