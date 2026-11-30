package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.SellableProduct;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class SalesProduct {
    private Map<String, String> productInstanceIds;
    private final String productTypeId;

    public SalesProduct(String str, Map<String, String> map) {
        s.t(str, "productTypeId cannot be null");
        s.t(map, "productInstanceIds cannot be null");
        this.productTypeId = str;
        this.productInstanceIds = q1.u(map);
    }

    public Map<String, String> getProductInstanceIds() {
        return this.productInstanceIds;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public void updateProductInstanceIds(String str, String str2) {
        this.productInstanceIds.put(str, str2);
    }

    public SalesProduct(SellableProduct sellableProduct) {
        s.t(sellableProduct, "productTypeId cannot be null");
        this.productTypeId = sellableProduct.getProductTypeId();
        this.productInstanceIds = q1.u(sellableProduct.getProductInstanceIds());
    }
}
