package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ExperienceOfferSets implements Serializable {
    private static final long serialVersionUID = 1;
    private final Experience experience;
    private final List<OfferTime> offerTimes;

    public ExperienceOfferSets(Experience experience, List<OfferTime> list) {
        this.experience = experience;
        this.offerTimes = list;
    }

    public Experience getExperience() {
        return this.experience;
    }

    public List<OfferTime> getOfferTimes() {
        return this.offerTimes;
    }
}
