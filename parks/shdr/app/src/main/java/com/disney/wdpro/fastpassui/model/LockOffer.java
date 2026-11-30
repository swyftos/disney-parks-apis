package com.disney.wdpro.fastpassui.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LockOffer {
    private final Offer offer;
    private final boolean offerChanged;

    public LockOffer(boolean z, Offer offer) {
        this.offerChanged = z;
        this.offer = offer;
    }

    public Offer getOffer() {
        return this.offer;
    }

    public boolean hasOfferChanged() {
        return this.offerChanged;
    }
}
