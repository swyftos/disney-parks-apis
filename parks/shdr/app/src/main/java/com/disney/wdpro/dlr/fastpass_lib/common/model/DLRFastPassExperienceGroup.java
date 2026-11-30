package com.disney.wdpro.dlr.fastpass_lib.common.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassExperienceGroup {
    private final List<DLRFastPassExperiencesOffers> experiences;
    private final String id;

    public DLRFastPassExperienceGroup(String str, List<DLRFastPassExperiencesOffers> list) {
        this.id = str;
        this.experiences = list;
    }

    public List<DLRFastPassExperiencesOffers> getExperiences() {
        return this.experiences;
    }

    public String getId() {
        return this.id;
    }
}
