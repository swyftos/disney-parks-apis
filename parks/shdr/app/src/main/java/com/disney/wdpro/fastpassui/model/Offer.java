package com.disney.wdpro.fastpassui.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Offer {
    private final Experience experience;
    private final OfferTime offerTime;

    public Offer(Experience experience, OfferTime offerTime) {
        this.experience = experience;
        this.offerTime = offerTime;
    }

    public Experience getExperience() {
        return this.experience;
    }

    public OfferTime getOfferTime() {
        return this.offerTime;
    }
}
