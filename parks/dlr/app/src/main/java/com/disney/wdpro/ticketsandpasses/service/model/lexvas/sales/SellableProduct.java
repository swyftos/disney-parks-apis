package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales;

import com.google.common.base.p;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class SellableProduct {
    private Map<String, String> productInstanceIds;
    private String productTypeId;
    private p<String> productTypeName = p.a();
    private boolean soldOut;

    public Map<String, String> getProductInstanceIds() {
        return this.productInstanceIds;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public p<String> getProductTypeName() {
        p<String> pVar = this.productTypeName;
        return pVar == null ? p.a() : pVar;
    }

    public boolean isSoldOut() {
        return this.soldOut;
    }
}
