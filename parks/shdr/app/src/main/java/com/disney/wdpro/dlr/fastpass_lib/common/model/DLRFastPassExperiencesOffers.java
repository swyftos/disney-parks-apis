package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.fastpassui.model.ExperienceStatus;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassExperiencesOffers {
    private final String id;
    private final List<DLRFastPassOfferResponse> offers;
    private final ExperienceStatus status;
    private final String type;

    public DLRFastPassExperiencesOffers(String str, List<DLRFastPassOfferResponse> list, ExperienceStatus experienceStatus, String str2) {
        this.id = str;
        this.offers = list;
        this.status = experienceStatus;
        this.type = str2;
    }

    public String getId() {
        return this.id;
    }

    public List<DLRFastPassOfferResponse> getOffers() {
        return this.offers;
    }

    public ExperienceStatus getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }
}
