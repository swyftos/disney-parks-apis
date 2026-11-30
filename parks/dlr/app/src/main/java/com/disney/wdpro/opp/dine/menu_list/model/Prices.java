package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Prices implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("PerServing")
    private p<PriceDetails> pricePerServing = p.a();

    @SerializedName("PerBottle")
    private p<PriceDetails> pricePerBottle = p.a();

    @SerializedName("PerGlass")
    private p<PriceDetails> pricePerGlass = p.a();

    public p<PriceDetails> getPerBottle() {
        return this.pricePerBottle;
    }

    public p<PriceDetails> getPerGlass() {
        return this.pricePerGlass;
    }

    public p<PriceDetails> getPerServing() {
        return this.pricePerServing;
    }
}
