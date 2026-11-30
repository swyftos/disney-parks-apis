package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Prices implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("PerServing")
    private Optional<PriceDetails> pricePerServing = Optional.absent();

    @SerializedName("PerBottle")
    private Optional<PriceDetails> pricePerBottle = Optional.absent();

    @SerializedName("PerGlass")
    private Optional<PriceDetails> pricePerGlass = Optional.absent();

    public Optional<PriceDetails> getPerBottle() {
        return this.pricePerBottle;
    }

    public Optional<PriceDetails> getPerGlass() {
        return this.pricePerGlass;
    }

    public Optional<PriceDetails> getPerServing() {
        return this.pricePerServing;
    }
}
