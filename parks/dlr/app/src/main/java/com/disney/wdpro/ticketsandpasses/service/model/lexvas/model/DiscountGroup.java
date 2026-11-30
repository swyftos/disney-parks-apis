package com.disney.wdpro.ticketsandpasses.service.model.lexvas.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class DiscountGroup {

    @SerializedName("priceGrid")
    private final p<List<PriceGrid>> priceGrids;

    public DiscountGroup(p<List<PriceGrid>> pVar) {
        this.priceGrids = pVar;
    }

    public p<List<PriceGrid>> getPriceGrids() {
        return this.priceGrids;
    }
}
