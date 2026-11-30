package com.disney.wdpro.secommerce.mvp.models;

import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DiscountGroup {
    private String id;
    private final p<List<PriceGrid>> priceGrid;

    public DiscountGroup(p<List<PriceGrid>> pVar, String str) {
        this.priceGrid = pVar;
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    public p<List<PriceGrid>> getPriceGrid() {
        return this.priceGrid;
    }
}
